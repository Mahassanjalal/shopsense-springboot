package com.shopsense.mapper;

import com.shopsense.entity.Customer;
import com.shopsense.model.CustomerDto;

public class CustomerMapper {
    // Convert from Request DTO to Entity
    public static Customer toEntity(CustomerDto dto) {
        Customer customer = new Customer();
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setPassword(dto.getPassword());
        customer.setAddress(dto.getAddress());
        customer.setStatus(dto.getStatus());
        customer.setEmailVerified(dto.isEmailVerified());
        customer.setRole(dto.getRole());
        return customer;
    }

    // Convert from Entity to Response DTO
    public static CustomerDto toDto(Customer customer) {
        CustomerDto dto = new CustomerDto();
        dto.setId(customer.getId());
        dto.setName(customer.getName());
        dto.setEmail(customer.getEmail());
        dto.setAddress(customer.getAddress());
        dto.setStatus(customer.getStatus());
        dto.setEmailVerified(customer.isEmailVerified());
        dto.setRole(customer.getRole());
        return dto;
    }
}
