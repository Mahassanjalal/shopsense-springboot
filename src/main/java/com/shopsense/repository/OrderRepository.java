package com.shopsense.repository;

import com.shopsense.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {
    List<Order> findByCustomerId(int customerId);
    @Query("select o from Order o join o.orderDetails d where d.seller.id= :sellerId")
    List<Order> findOrdersBySellerId(@Param("sellerId") int sellerId);
    @Query("SELECT o FROM Order o JOIN o.orderDetails d WHERE d.status = 'Shipped'")
    List<Order> findOrdersWithShippedItems();
}
