package prisleas.login.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import prisleas.login.models.User;
import prisleas.login.domain.UserService;
import prisleas.login.tools.Log;

import java.util.List;
import java.util.Map;

@Controller
public class LoginController {

    @Autowired
    private transient UserService userService;

    public LoginController(UserService userService) {
        this.userService = userService;
    }

    @RequestMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @GetMapping("/register")
    public String registerPage() {
        return "register"; // 返回 register.html
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestParam Map<String, String> user) {
        try {
            String username = user.get("username");
            String password = user.get("password");

            Log.log("Accessing /register in LoginController");


            // Check if username and password are provided
            if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username and password must not be empty");
            }

            userService.registerUser(username, password);

            Log.log("Registered user details: " + "username=" + username + ", password=" + password);

            return ResponseEntity.status(HttpStatus.CREATED).body("User registered successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // 返回 login.html
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody Map<String, String> user) {

        Log.log("Accessing /login in LoginController");

        String username = user.get("username");
        String password = user.get("password");

        // Check if username and password are provided
        if (username == null || username.isEmpty() || password == null || password.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Username and password must not be empty");
        }

        try {
            // Authenticate user
            User authenticatedUser = userService.authenticateUser(username, password);

            Log.log("Entered user details: " + authenticatedUser);

            // Return success message
//            return ResponseEntity.ok("Login successful for user: " + authenticatedUser.getUsername());
            return ResponseEntity.status(HttpStatus.OK).body("User logged in successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid username or password");
        }
    }
}
