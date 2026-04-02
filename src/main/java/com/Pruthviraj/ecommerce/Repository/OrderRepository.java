package com.Pruthviraj.ecommerce.Repository;

import com.Pruthviraj.ecommerce.Model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {
}
