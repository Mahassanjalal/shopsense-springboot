package com.shopsense.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@Entity
@Table(name = "revenue_profit")
public class RevenueProfit {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "seller_id", nullable = false)
    private Seller seller;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_details_id", nullable = false)
    private OrderDetails orderDetails;

    @Column(name = "delivery_date", nullable = false)
    private Date deliveryDate;

    @Column(name = "revenue", nullable = false)
    private double revenue;

    @Column(name = "costs", nullable = false)
    private double costs;

    @Column(name = "platform_profit", nullable = false)
    private double platformProfit;

    @Column(name = "seller_profit", nullable = false)
    private double sellerProfit;

}
