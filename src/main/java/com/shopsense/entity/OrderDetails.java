package com.shopsense.entity;

import jakarta.persistence.*;
import lombok.*;

import java.sql.Date;

@Entity
@Table(name = "order_details")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderDetails {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private Order order; // Many-to-One relationship with Order

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product; // Relationship with Product entity

    @ManyToOne
    @JoinColumn(name = "seller_id", nullable = false)
    private Seller seller; // Relationship with Seller entity

    private String storeName;

    private String productName;

    private double productUnitPrice;

    private String productThumbnailUrl;

    private String status;

    private int quantity;

    private double subTotal;

    private Date deliveryDate;
}
