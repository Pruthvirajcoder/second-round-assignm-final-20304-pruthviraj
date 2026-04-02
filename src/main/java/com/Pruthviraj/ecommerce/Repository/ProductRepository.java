package com.Pruthviraj.ecommerce.Repository;

import com.Pruthviraj.ecommerce.Model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
