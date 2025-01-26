package com.shopsense.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RevenueProfitDto {
	private int id;
	private int sellerId;
	private int orderId;
	private Date deliveryDate;
	private int orderDetailsId;
	private double revenue;
	private double costs;
	private double platformProfit;
	private double sellerProfit;
}
