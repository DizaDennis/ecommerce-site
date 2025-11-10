package com.example.ecommercesite.model;


import jakarta.persistence.*;
import lombok.*;
import org.springframework.cglib.beans.FixedKeySet;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode
public class Cart {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    @OneToOne
    private User user;

    @OneToMany(mappedBy = "cart", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<CartItem> cartItemsSet = new HashSet<>();
    private double totalPrice;

    private int totalQuantity;
    private int totalMrpPrice;
    private int discount;

    private String couponCode;


}
