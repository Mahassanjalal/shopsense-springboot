package com.shopsense.mapper;

import com.shopsense.entity.Seller;
import com.shopsense.model.SellerDto;

public class SellerMapper {
    // Convert from Request DTO to Entity
    public static Seller toEntity(SellerDto dto) {
        Seller seller = new Seller();
        seller.setName(dto.getName());
        seller.setStoreName(dto.getStoreName());
        seller.setOfficeAddress(dto.getOfficeAddress());
        seller.setEmail(dto.getEmail());
        seller.setPassword(dto.getPassword());
        seller.setBalance(dto.getBalance());
        seller.setHolderName(dto.getHolderName());
        seller.setAccountNumber(dto.getAccountNumber());
        seller.setBankName(dto.getBankName());
        seller.setBranchName(dto.getBranchName());
        seller.setStatus(dto.getStatus());
        seller.setRole(dto.getRole());
        return seller;
    }

    // Convert from Entity to Response DTO
    public static SellerDto toDto(Seller seller) {
        SellerDto dto = new SellerDto();
        dto.setId(seller.getId());
        dto.setName(seller.getName());
        dto.setStoreName(seller.getStoreName());
        dto.setOfficeAddress(seller.getOfficeAddress());
        dto.setEmail(seller.getEmail());
        dto.setBalance(seller.getBalance());
        dto.setHolderName(seller.getHolderName());
        dto.setAccountNumber(seller.getAccountNumber());
        dto.setBankName(seller.getBankName());
        dto.setBranchName(seller.getBranchName());
        dto.setStatus(seller.getStatus());
        dto.setRole(seller.getRole());
        return dto;
    }
}
