package prisleas.transaction.domain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.stripe.Stripe;
import com.stripe.exception.StripeException;

import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import jakarta.annotation.PostConstruct;

import java.math.BigDecimal;

@Service
public class PaymentService {

    @Value("${api.stripe.key}")
    private String stripeApiKey;

    private final String clientUrl = "https://localhost:443";

    @PostConstruct
    public void init(){
        Stripe.apiKey = stripeApiKey;
    }


    public Session createPaymentSession(double amount){

        try {

            SessionCreateParams.Builder sessionCreateParamsBuilder =SessionCreateParams.builder()
                    .setMode(SessionCreateParams.Mode.PAYMENT)
                    .setSuccessUrl(clientUrl+"/success?session_id={CHECKOUT_SESSION_ID}")
                    .setCancelUrl(clientUrl+"/failure");

            sessionCreateParamsBuilder.addLineItem(
                    SessionCreateParams.LineItem.builder()
                            .setQuantity(1L)
                            .setPriceData(SessionCreateParams.LineItem.PriceData
                                    .builder()
                                    .setProductData(SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                            .setName("Prisleas")
                                            .build()
                                    )
                                    .setCurrency("eur")
                                    .setUnitAmountDecimal(BigDecimal.valueOf(amount * 100))
                                    .build())
                            .build()
            ).build();

            SessionCreateParams.PaymentIntentData paymentIntentData=
                    SessionCreateParams.PaymentIntentData.builder()
                            .build();
            sessionCreateParamsBuilder.setPaymentIntentData(paymentIntentData);
            Session session = Session.create(sessionCreateParamsBuilder.build());
            return session;
        }catch (StripeException e){
            e.printStackTrace();
            return null;
        }
    }

    public boolean checkPaymentStatus(String sessionid) {
        try {
            Session session = Session.retrieve(sessionid);
            return session.getPaymentStatus().equals("paid");
        } catch (StripeException e) {
            e.printStackTrace();
            return false;
        }
    }
}

