package com.Pruthviraj.ecommerce.Controller;

import com.Pruthviraj.ecommerce.Service.PaymentService;
import com.stripe.model.PaymentIntent;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    PaymentService service;

    @PostMapping
    public PaymentIntent pay(@RequestParam Double amount) throws Exception {
        return service.pay(amount);
    }
}
