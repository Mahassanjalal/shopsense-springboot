package com.shopsense.model;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.sql.Date;
import java.util.List;

@Data
@AllArgsConstructor
public class OrderDto {
	int id;
	Date orderDate;
	double orderTotal;
	int customerId;
	double discount;
	double shippingCharge;
	double tax;
	String shippingStreet;
	String shippingCity;
	String shippingPostCode;
	String shippingState;
	String shippingCountry;
	String status;
	double subTotal;
	String paymentStatus;
	String paymentMethod;
	String cardNumber;
	String cardCvv;
	String cardHolderName;
	String cardExpiryDate;
	double gatewayFee;
	List<OrderDetailsDto> orderDetails;
}
