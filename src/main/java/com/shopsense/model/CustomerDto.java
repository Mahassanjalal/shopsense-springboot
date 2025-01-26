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
public class CustomerDto {
	int id;
	String name;
	String email;
	String password;
	String address;
	String status;
	boolean emailVerified;
	Role role;
}
