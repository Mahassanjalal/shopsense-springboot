package com.shopsense.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.Date;

@Data
@AllArgsConstructor
public class OrderDetailsDto {
	int id;
	int orderId;
	int productId;
	String storeName;
	String productName;
	double productUnitPrice;
	String productThumbnailUrl;
	String status;
	int quantity;
	double subTotal;
	Date deliveryDate;
}
