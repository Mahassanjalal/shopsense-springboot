package com.shopsense.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private Date orderDate;

    private double orderTotal;

    @ManyToOne
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer; // Relationship with Customer entity

    private double discount;

    private double shippingCharge;

    private double tax;

    private String shippingStreet;

    private String shippingCity;

    private String shippingPostCode;

    private String shippingState;

    private String shippingCountry;

    private String status;

    private double subTotal;

    private String paymentStatus;

    private String paymentMethod;

    private String cardNumber;

    private String cardCvv;

    private String cardHolderName;

    private String cardExpiryDate;

    private double gatewayFee;

    // One-to-Many relationship with OrderDetailItem
    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<OrderDetails> orderDetails;
}

