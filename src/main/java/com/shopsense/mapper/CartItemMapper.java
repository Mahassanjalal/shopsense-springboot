package com.shopsense.mapper;

import com.shopsense.entity.CartItem;
import com.shopsense.entity.Customer;
import com.shopsense.entity.Product;
import com.shopsense.entity.Seller;
import com.shopsense.model.CartItemDto;

public class CartItemMapper {
    public static CartItemDto toDto(CartItem cartItem) {
        CartItemDto dto = new CartItemDto();
        dto.setId(cartItem.getId());
        dto.setCustomerId(cartItem.getCustomer().getId());
        dto.setProductId(cartItem.getProduct().getId());
        dto.setSellerId(cartItem.getSeller().getId());
        dto.setStoreName(cartItem.getSeller().getStoreName());
        dto.setProductName(cartItem.getProduct().getTitle());
        dto.setProductThumbnailUrl(cartItem.getProduct().getThumbnailUrl());
        dto.setProductUnitPrice(cartItem.getProductUnitPrice());
        dto.setProductQuantity(cartItem.getProductQuantity());
        dto.setSubTotal(cartItem.getSubTotal());
        return dto;
    }

    public static CartItem toEntity(CartItemDto dto, Customer customer, Product product, Seller seller) {
        CartItem item = new CartItem();
        item.setId(dto.getId());
        item.setCustomer(customer);
        item.setProduct(product);
        item.setSeller(seller);
        item.setProductUnitPrice(dto.getProductUnitPrice());
        item.setProductQuantity(dto.getProductQuantity());
        item.setSubTotal(dto.getSubTotal());
        return item;
    }
}
