package com.shopsense.repository;

import com.shopsense.dto.WithdrawalAdmin;
import com.shopsense.entity.Withdrawal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WithdrawalRepository extends JpaRepository<Withdrawal, Integer> {
    @Query("""
        SELECT new com.shopsense.dto.WithdrawalAdmin(
            w.id,
            s.id,
            s.storeName, 
            s.holderName, 
            s.accountNumber, 
            s.bankName, 
            s.branchName, 
            w.requestDate, 
            w.amount, 
            w.paymentDate, 
            w.status
        )
        FROM Withdrawal w
        JOIN w.seller s
        ORDER BY w.id DESC
    """)
    List<WithdrawalAdmin> findAllWithdrawalsForAdmin();

    List<Withdrawal> findBySellerId(int sellerId);
}
