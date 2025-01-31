package com.shopsense.entity;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Entity
@Table(name = "products")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "thumbnail_url", nullable = false)
    private String thumbnailUrl;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "regular_price", nullable = false)
    private String regularPrice;

    @Column(name = "sale_price")
    private String salePrice;

    @ManyToOne
    @JoinColumn(name = "category", nullable = false)
    private Category category;

    @Column(name = "stock_status", nullable = false)
    private String stockStatus;

    @Column(name = "stock_count", nullable = false)
    private String stockCount;

    @Column(name = "status", nullable = false)
    private String status;

    @ManyToOne // Many products can belong to one seller
    @JoinColumn(name = "seller_id", nullable = false) // Maps seller_id as a foreign key
    private Seller seller;

}
