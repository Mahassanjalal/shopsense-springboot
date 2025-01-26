package com.shopsense.mapper;

import com.shopsense.entity.OrderDetails;
import com.shopsense.model.OrderDetailsDto;

public class OrderDetailsMapper {
    // Convert Entity to DTO
    public static OrderDetailsDto toDTO(OrderDetails item) {
        return new OrderDetailsDto(
                item.getId(),
                item.getOrder().getId(), // Order ID
                item.getProduct().getId(), // Product ID
                item.getStoreName(),
                item.getProductName(),
                item.getProductUnitPrice(),
                item.getProductThumbnailUrl(),
                item.getStatus(),
                item.getQuantity(),
                item.getSubTotal(),
                item.getDeliveryDate()
        );
    }

    // Convert DTO to Entity
    public static OrderDetails toEntity(OrderDetailsDto dto) {
        OrderDetails item = new OrderDetails();
        item.setId(dto.getId());
        // Set order, product, and seller separately in service layer
        item.setStoreName(dto.getStoreName());
        item.setProductName(dto.getProductName());
        item.setProductUnitPrice(dto.getProductUnitPrice());
        item.setProductThumbnailUrl(dto.getProductThumbnailUrl());
        item.setStatus(dto.getStatus());
        item.setQuantity(dto.getQuantity());
        item.setSubTotal(dto.getSubTotal());
        item.setDeliveryDate(dto.getDeliveryDate());
        return item;
    }
}
