package com.shopsense.mapper;

import com.shopsense.entity.Category;
import com.shopsense.entity.Product;
import com.shopsense.entity.Seller;
import com.shopsense.model.ProductDto;

public class ProductMapper {
    // Convert Request DTO to Entity
    public static Product toEntity(ProductDto dto, Seller seller, Category category) {
        Product product = new Product();
        product.setTitle(dto.getTitle());
        product.setThumbnailUrl(dto.getThumbnailUrl());
        product.setDescription(dto.getDescription());
        product.setRegularPrice(dto.getRegularPrice());
        product.setSalePrice(dto.getSalePrice());
        product.setCategory(category);
        product.setStockStatus(dto.getStockStatus());
        product.setStockCount(dto.getStockCount());
        product.setStatus(dto.getStatus());
        product.setSeller(seller); // Set the seller entity
        return product;
    }

    // Convert Entity to Response DTO
    public static ProductDto toDto(Product product) {
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setTitle(product.getTitle());
        dto.setThumbnailUrl(product.getThumbnailUrl());
        dto.setDescription(product.getDescription());
        dto.setRegularPrice(product.getRegularPrice());
        dto.setSalePrice(product.getSalePrice());
        dto.setCategory(product.getCategory().getTitle());
        dto.setCategoryId(product.getCategory().getId());
        dto.setStockStatus(product.getStockStatus());
        dto.setStockCount(product.getStockCount());
        dto.setStatus(product.getStatus());
        dto.setSellerId(product.getSeller().getId());
        dto.setStoreName(product.getSeller().getStoreName());
        return dto;
    }
}
