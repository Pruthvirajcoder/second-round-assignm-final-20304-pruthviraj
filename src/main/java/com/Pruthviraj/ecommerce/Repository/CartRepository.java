package com.Pruthviraj.ecommerce.Repository;

import com.Pruthviraj.ecommerce.Model.Cart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CartRepository extends JpaRepository<Cart,Long> {
}
