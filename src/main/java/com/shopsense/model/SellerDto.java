package com.shopsense.model;

import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
public class SellerDto {
	private int id;
	private String name;
	private String storeName;
	private String officeAddress;
	private String email;
	private String password;
	private double balance;
	private String holderName;
	private String accountNumber;
	private String bankName;
	private String branchName;
	private String status;
	private Role role;
}
