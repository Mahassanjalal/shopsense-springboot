package com.shopsense.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Date;

@Data
@Entity
@Table(name = "withdrawals")
public class Withdrawal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @ManyToOne()
    @JoinColumn(name = "seller_id", nullable = false)
    private Seller seller;

    @Column(name = "request_date", nullable = false)
    private Date requestDate;

    @Column(name = "amount", nullable = false)
    private double amount;

    @Column(name = "payment_date")
    private Date paymentDate;

    @Column(name = "status", nullable = false, length = 20)
    private String status;
}
