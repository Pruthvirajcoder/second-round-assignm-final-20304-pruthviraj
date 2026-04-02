package com.Pruthviraj.ecommerce.Service;

import com.stripe.Stripe;
import com.stripe.model.PaymentIntent;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
public class PaymentService {

    @Value("${stripe.api.key}")
    private String key;

    public PaymentIntent pay(Double amount) throws Exception {

        Stripe.apiKey = key;

        Map<String, Object> params = new HashMap<>();
        params.put("amount", (int)(amount * 100));
        params.put("currency", "usd");

        return PaymentIntent.create(params);
    }
}
