package com.shopsense.repository;

import com.shopsense.entity.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VerificationCodeRepository extends JpaRepository<VerificationCode, Integer> {

    // Find a verification code by customer (user) ID
    VerificationCode findByCustomerId(int customerId);
    // Exist by customer id
    boolean existsByCustomerId(int customerId);
    // delete by customer id
    void deleteByCustomerId(int customerId);
    // Optionally, find by customer ID and code (for validation use cases)
    VerificationCode findByCustomerIdAndCode(int customerId, Integer code);
}
