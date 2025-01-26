package com.shopsense.repository;

import com.shopsense.entity.OrderDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderDetailsRepository extends JpaRepository<OrderDetails, Integer> {
    List<OrderDetails> findByOrderIdAndSellerId(Integer orderId, Integer sellerId);
    List<OrderDetails> findByOrderId(Integer orderId);

    @Query("""
        SELECT COUNT(od.id) > 0 
        FROM OrderDetails od 
        JOIN od.order o 
        WHERE od.product.id = :productId 
          AND o.customer.id = :customerId
    """)
    boolean isProductPurchased(@Param("customerId") int customerId, @Param("productId") int productId);
}
