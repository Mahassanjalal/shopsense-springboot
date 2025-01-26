package com.shopsense.mapper;

import com.shopsense.entity.Admin;
import com.shopsense.model.AdminDto;

public class AdminMapper {
    public static Admin toEntity(AdminDto dto) {
        Admin admin = new Admin();
        admin.setName(dto.getName());
        admin.setEmail(dto.getEmail());
        admin.setPassword(dto.getPassword());
        admin.setRole(dto.getRole());
        return admin;
    }

    public static AdminDto toDto(Admin admin) {
        AdminDto dto = new AdminDto();
        dto.setId(admin.getId());
        dto.setName(admin.getName());
        dto.setEmail(admin.getEmail());
        dto.setRole(admin.getRole());
        return dto;
    }
}
