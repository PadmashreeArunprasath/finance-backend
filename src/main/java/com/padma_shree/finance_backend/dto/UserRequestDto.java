package com.padma_shree.finance_backend.dto;

import com.padma_shree.finance_backend.entity.enums.Role;
import com.padma_shree.finance_backend.entity.enums.UserStatus;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public class UserRequestDto {
	@NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Invalid email")
    private String email;
    
	private Role role;
	
	private UserStatus status;
	
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Role getRole() {
		return role;
	}
	public void setRole(Role role) {
		this.role = role;
	}
	public UserStatus getStatus() {
		return status;
	}
	public void setStatus(UserStatus status) {
		this.status = status;
	}
}
