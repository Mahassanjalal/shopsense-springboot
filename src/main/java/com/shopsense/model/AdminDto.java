package com.shopsense.model;

import lombok.Data;

@Data
public class AdminDto {
	int id;
	String name;
	String email;
	String password;
	Role role;
}
