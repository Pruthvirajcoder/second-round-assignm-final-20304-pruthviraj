package com.Pruthviraj.ecommerce.Controller;

import com.Pruthviraj.ecommerce.Model.Order;
import com.Pruthviraj.ecommerce.Model.User;
import com.Pruthviraj.ecommerce.Repository.UserRepository;
import com.Pruthviraj.ecommerce.Service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    OrderService service;

    @Autowired
    UserRepository userRepo;

    @PostMapping("/create")
    public Order create(@RequestParam Long userId,
                        @RequestParam double total) {

        User user = userRepo.findById(userId).orElseThrow();
        return service.create(user, total);
    }
}
