package com.Pruthviraj.ecommerce.Controller;

import com.Pruthviraj.ecommerce.Service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cart")
public class CartController {

    @Autowired
    CartService service;

    @PostMapping("/add")
    public String add(@RequestParam Long cartId,
                      @RequestParam Long productId,
                      @RequestParam int qty) {

        service.add(cartId, productId, qty);
        return "Added to cart";
    }
}