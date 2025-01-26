package com.shopsense.repository;

import com.shopsense.entity.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Integer> {
    @Query("select c from Coupon c where c.status='Active' and c.couponCode=:couponCode")
    Coupon findByCouponCode(@Param("couponCode") String couponCode);
}
