package com.jmendoza.springboot.twofa.service;

import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.InternalAuthenticationServiceException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import com.jmendoza.springboot.twofa.exception.MissingTOTPKeyAuthenticatorException;
import com.jmendoza.springboot.twofa.model.User;
import com.jmendoza.springboot.twofa.model.VerificationToken;
import com.jmendoza.springboot.twofa.repository.UserRepository;
import com.jmendoza.springboot.twofa.repository.VerificationTokenRepository;
import com.jmendoza.springboot.twofa.security.TOTPAuthenticator;

@Component
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TOTPAuthenticator totpAuthenticator;

    @Autowired
    private Environment env;

    @Autowired
    private MailService mailService;

    @Autowired
    private VerificationTokenRepository tokenRepository;

    @Bean
    private PasswordEncoder encoder() {
        return new BCryptPasswordEncoder();
    }

    public boolean validatePsw(User user) {
        Optional<User> op_user = userRepository.findById(user.getUsername());
        if (op_user.isPresent() == false) {
            return false;
        }
        User s_user = op_user.get();
        if (s_user.getActivated() == false) {
            return false;
        }
        return encoder().matches(user.getPassword(), s_user.getPassword());
    }

    public User createUser(User user) {
        user.setPassword(encoder().encode(user.getPassword()));
        // 还未激活
        user.setActivated(false);
        user.setSecret(totpAuthenticator.generateSecret());
        
        User retUsr = userRepository.save(user);
    
        String token = generateVerificationToken(user);
        mailService.sendVerificationEmail(user.getEmail(), token);

        return retUsr;
    }


    // 生成 token 并保存到数据库
    private String generateVerificationToken(User user) {
        String token = UUID.randomUUID().toString();

        VerificationToken verificationToken = new VerificationToken(token, user);

        tokenRepository.save(verificationToken);

        return token;
    }

    public String generateOTPProtocol(String userName) {
        User user = userRepository.findById(userName).get();
        return String.format("otpauth://totp/%s:%s?secret=%s&issuer=%s", userName, userName + "@domain.com", user.getSecret(),env.getRequiredProperty("2fa.application.name"));
    }

    public String generateQRCode(String otpProtocol) throws Throwable {
        return totpAuthenticator.generateQRCode(otpProtocol);
    }

    public boolean validateTotp(String userName, Integer totpKey) {
        User user = userRepository.getOne(userName);
        String secret = user.getSecret();
        if (StringUtils.hasText(secret)) {
            if (totpKey != null) {
                try {
                    if (!totpAuthenticator.verifyCode(secret, totpKey, Integer.parseInt(env.getRequiredProperty("2fa.application.time")))) {
                        System.out.printf("Code %d was not valid", totpKey);
                        throw new BadCredentialsException(
                                "Invalid TOTP code");
                    }
                } catch (InvalidKeyException | NoSuchAlgorithmException e) {
                    throw new InternalAuthenticationServiceException(
                            "TOTP code verification failed", e);
                }
            } else {
                throw new MissingTOTPKeyAuthenticatorException(
                        "TOTP code is mandatory");
            }
        }
        return true;
    }
}
