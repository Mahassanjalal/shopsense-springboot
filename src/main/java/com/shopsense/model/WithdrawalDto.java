package com.shopsense.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WithdrawalDto {
	private int id;
	private int sellerId;
	private Date requestDate;
	private double amount;
	private Date paymentDate;
	private String status;
}
