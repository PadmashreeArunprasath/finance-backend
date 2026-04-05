package com.padma_shree.finance_backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.padma_shree.finance_backend.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
}
