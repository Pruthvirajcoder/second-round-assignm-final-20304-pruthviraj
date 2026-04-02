package com.Pruthviraj.ecommerce.Service;

import com.Pruthviraj.ecommerce.Model.Order;
import com.Pruthviraj.ecommerce.Model.PaymentStatus;
import com.Pruthviraj.ecommerce.Model.User;
import com.Pruthviraj.ecommerce.Repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    @Autowired
    OrderRepository repo;

    public Order create(User user, double total) {

        Order o = new Order();
        o.setUser(user);
        o.setTotalPrice(total);
        o.setPaymentStatus(PaymentStatus.PENDING);

        return repo.save(o);
    }
}
