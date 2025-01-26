package com.shopsense.mapper;

import com.shopsense.entity.Order;
import com.shopsense.entity.OrderDetails;
import com.shopsense.entity.RevenueProfit;
import com.shopsense.entity.Seller;
import com.shopsense.model.RevenueProfitDto;

public class RevenueProfitMapper {
    public static RevenueProfitDto toDto(RevenueProfit revenueProfit) {
        return new RevenueProfitDto(
                revenueProfit.getId(),
                revenueProfit.getSeller().getId(),
                revenueProfit.getOrder().getId(),
                revenueProfit.getDeliveryDate(),
                revenueProfit.getOrderDetails().getId(),
                revenueProfit.getRevenue(),
                revenueProfit.getCosts(),
                revenueProfit.getPlatformProfit(),
                revenueProfit.getSellerProfit()
        );
    }

    public static RevenueProfit toEntity(RevenueProfitDto revenueProfitDto, Seller seller, Order order, OrderDetails orderDetails) {
        RevenueProfit revenueProfit = new RevenueProfit();
        revenueProfit.setSeller(seller);
        revenueProfit.setOrder(order);
        revenueProfit.setOrderDetails(orderDetails);
        revenueProfit.setDeliveryDate(revenueProfitDto.getDeliveryDate());
        revenueProfit.setRevenue(revenueProfitDto.getRevenue());
        revenueProfit.setCosts(revenueProfitDto.getCosts());
        revenueProfit.setPlatformProfit(revenueProfitDto.getPlatformProfit());
        revenueProfit.setSellerProfit(revenueProfitDto.getSellerProfit());
        return revenueProfit;
    }
}
