package com.shopsense.model;

import lombok.*;

@Data
public class ProductDto {
	int id;
	String title;
	String thumbnailUrl;
	String description;
	String regularPrice;
	String salePrice;
	String category;
	int categoryId;
	String stockStatus;
	String stockCount;
	int sellerId;
	String storeName;
	String status;
}
