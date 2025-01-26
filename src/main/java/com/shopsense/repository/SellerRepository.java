package com.shopsense.repository;

import com.shopsense.entity.Seller;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SellerRepository extends JpaRepository<Seller, Integer> {
    Optional<Seller> findByEmail(String email); // Example query to find a seller by email
    Optional<Seller> findByEmailAndPassword(String email, String password);
}
