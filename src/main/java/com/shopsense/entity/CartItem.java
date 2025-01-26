package com.shopsense.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "cart_items")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    @ManyToOne()
    @JoinColumn(name = "seller_id", nullable = false)
    private Seller seller;

    @Column(name = "product_unit_price", nullable = false)
    private double productUnitPrice;

    @Column(name = "product_quantity", nullable = false)
    private int productQuantity;

    @Column(name = "sub_total", nullable = false)
    private double subTotal;
}
