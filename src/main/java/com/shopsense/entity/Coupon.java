package com.shopsense.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "coupons")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Coupon {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "coupon_code", nullable = false, unique = true, length = 50)
    private String couponCode;

    @Column(name = "coupon_value", nullable = false)
    private int couponValue;

    @Column(name = "coupon_type", nullable = false, length = 20)
    private String couponType;

    @Column(name = "status", nullable = false, length = 10)
    private String status;

}
