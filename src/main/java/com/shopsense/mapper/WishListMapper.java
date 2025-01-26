package com.shopsense.mapper;

import com.shopsense.entity.Customer;
import com.shopsense.entity.Product;
import com.shopsense.entity.Wishlist;
import com.shopsense.model.WishListDto;

public class WishListMapper {

    public static WishListDto toDto(Wishlist wishList) {
        WishListDto dto = new WishListDto();
        dto.setWishlistId(wishList.getWishlistId());
        dto.setCustomerId(wishList.getCustomer().getId());
        dto.setProductId(wishList.getProduct().getId());
        return dto;
    }

    public static Wishlist toEntity(WishListDto wishList, Customer customer, Product product) {
        Wishlist entity = new Wishlist();
        entity.setWishlistId(wishList.getWishlistId());
        entity.setCustomer(customer);
        entity.setProduct(product);
        return entity;
    }
}
