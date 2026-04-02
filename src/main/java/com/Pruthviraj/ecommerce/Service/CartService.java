package com.Pruthviraj.ecommerce.Service;

import com.Pruthviraj.ecommerce.Model.Cart;
import com.Pruthviraj.ecommerce.Model.CartItem;
import com.Pruthviraj.ecommerce.Model.Product;
import com.Pruthviraj.ecommerce.Repository.CartRepository;
import com.Pruthviraj.ecommerce.Repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CartService {

    @Autowired
    CartRepository cartRepo;
    @Autowired
    ProductRepository productRepo;

    public void add(Long cartId, Long productId, int qty) {

        Cart cart = cartRepo.findById(cartId).orElseThrow();
        Product product = productRepo.findById(productId).orElseThrow();

        CartItem item = new CartItem();
        item.setCart(cart);
        item.setProduct(product);
        item.setQuantity(qty);

        cart.getItems().add(item);
        cartRepo.save(cart);
    }
}
