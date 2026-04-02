package com.Pruthviraj.ecommerce.Model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.List;
@Data
@Entity
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @OneToOne
    private User user;

    @OneToMany(mappedBy = "cart" ,cascade=CascadeType.ALL)
    private List<CartItem> items;

}
