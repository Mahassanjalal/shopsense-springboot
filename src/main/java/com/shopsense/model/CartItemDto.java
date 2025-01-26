package com.shopsense.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemDto {
	int id;
	int customerId;
	int productId;
	int sellerId;
	String storeName;
	String productName;
	String productThumbnailUrl;
	double productUnitPrice;
	int productQuantity;
	double subTotal;
}
