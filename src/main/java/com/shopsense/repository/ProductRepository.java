package com.shopsense.repository;

import com.shopsense.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {
//    List<Product> findByCategoryContains(String category);
    List<Product> findBySellerId(int id);
    @Query(value = "SELECT p FROM Product p " +
            "JOIN p.seller s " + // Assuming the relationship is mapped correctly in Product
            "WHERE p.status = 'Active' " +
            "AND s.status = 'Active' " +
            "AND p.title LIKE :q")
    List<Product> findActiveProductsByTitle(@Param("q") String q);
}
