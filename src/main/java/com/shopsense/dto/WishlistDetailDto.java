package com.shopsense.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WishlistDetailDto {
	private int customerId;
	private int productId;
	private String title;
	private String thumbnailUrl;
	private String salePrice;
	private String stockStatus;
}
