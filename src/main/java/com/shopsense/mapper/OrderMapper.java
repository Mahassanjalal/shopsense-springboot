package com.shopsense.mapper;

import com.shopsense.entity.Customer;
import com.shopsense.entity.Order;
import com.shopsense.entity.OrderDetails;
import com.shopsense.model.OrderDetailsDto;
import com.shopsense.model.OrderDto;

import java.util.List;
import java.util.stream.Collectors;

public class OrderMapper {
    // Convert Entity to DTO
    public static OrderDto toDTO(Order order) {
        return new OrderDto(
                order.getId(),
                order.getOrderDate(),
                order.getOrderTotal(),
                order.getCustomer().getId(), // Customer ID
                order.getDiscount(),
                order.getShippingCharge(),
                order.getTax(),
                order.getShippingStreet(),
                order.getShippingCity(),
                order.getShippingPostCode(),
                order.getShippingState(),
                order.getShippingCountry(),
                order.getStatus(),
                order.getSubTotal(),
                order.getPaymentStatus(),
                order.getPaymentMethod(),
                order.getCardNumber(),
                order.getCardCvv(),
                order.getCardHolderName(),
                order.getCardExpiryDate(),
                order.getGatewayFee(),
                order.getOrderDetails().stream().map(OrderDetailsMapper::toDTO).toList()
        );
    }
    public static Order toEntity(OrderDto orderDTO, Customer customer) {
        Order order = new Order();
        order.setId(orderDTO.getId());
        order.setOrderDate(orderDTO.getOrderDate());
        order.setOrderTotal(orderDTO.getOrderTotal());
        order.setCustomer(customer);
        order.setDiscount(orderDTO.getDiscount());
        order.setShippingCharge(orderDTO.getShippingCharge());
        order.setTax(orderDTO.getTax());
        order.setShippingStreet(orderDTO.getShippingStreet());
        order.setShippingCity(orderDTO.getShippingCity());
        order.setShippingPostCode(orderDTO.getShippingPostCode());
        order.setShippingState(orderDTO.getShippingState());
        order.setShippingCountry(orderDTO.getShippingCountry());
        order.setStatus(orderDTO.getStatus());
        order.setSubTotal(orderDTO.getSubTotal());
        order.setPaymentStatus(orderDTO.getPaymentStatus());
        order.setPaymentMethod(orderDTO.getPaymentMethod());
        order.setCardNumber(orderDTO.getCardNumber());
        order.setCardCvv(orderDTO.getCardCvv());
        order.setCardHolderName(orderDTO.getCardHolderName());
        order.setCardExpiryDate(orderDTO.getCardExpiryDate());
        order.setGatewayFee(orderDTO.getGatewayFee());
//        order.setOrderDetails(orderDTO.getOrderDetails().stream().map(OrderDetailsMapper::toEntity).toList());
        return order;
    }
}
