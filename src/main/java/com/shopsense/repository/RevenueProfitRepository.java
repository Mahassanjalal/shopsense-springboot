package com.shopsense.repository;

import com.shopsense.entity.RevenueProfit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RevenueProfitRepository extends JpaRepository<RevenueProfit, Integer> {
}
