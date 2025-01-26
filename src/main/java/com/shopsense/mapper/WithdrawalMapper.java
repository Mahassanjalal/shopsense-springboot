package com.shopsense.mapper;

import com.shopsense.entity.Seller;
import com.shopsense.entity.Withdrawal;
import com.shopsense.model.WithdrawalDto;

public class WithdrawalMapper {

    public static Withdrawal toEntity(WithdrawalDto withdrawalDto, Seller seller) {
        Withdrawal withdrawal = new Withdrawal();
        withdrawal.setId(withdrawalDto.getId());
        withdrawal.setAmount(withdrawalDto.getAmount());
        withdrawal.setStatus(withdrawalDto.getStatus());
        withdrawal.setSeller(seller);
        withdrawal.setRequestDate(withdrawalDto.getRequestDate());
        withdrawal.setPaymentDate(withdrawalDto.getPaymentDate());
        return withdrawal;
    }

    public static WithdrawalDto toDto(Withdrawal withdrawal) {
        WithdrawalDto withdrawalDto = new WithdrawalDto();
        withdrawalDto.setId(withdrawal.getId());
        withdrawalDto.setAmount(withdrawal.getAmount());
        withdrawalDto.setStatus(withdrawal.getStatus());
        withdrawalDto.setRequestDate(withdrawal.getRequestDate());
        withdrawalDto.setPaymentDate(withdrawal.getPaymentDate());
        withdrawalDto.setSellerId(withdrawal.getSeller().getId());
        return withdrawalDto;
    }
}
