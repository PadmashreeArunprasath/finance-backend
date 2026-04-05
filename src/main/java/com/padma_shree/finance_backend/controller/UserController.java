package com.padma_shree.finance_backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.padma_shree.finance_backend.dto.UserRequestDto;
import com.padma_shree.finance_backend.entity.User;
import com.padma_shree.finance_backend.service.UserService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/api/users")
public class UserController {

    @Autowired
    private UserService userService;

    // CREATE USER (Admin only)
    @PostMapping
    public User createUser(@RequestParam(required = false) Long userId ,
    		 @Valid @RequestBody UserRequestDto user) {
        return userService.createUser(userId, user);
    }

    // GET ALL USERS (Admin + Analyst)
    @GetMapping
    public List<User> getAllUsers( @RequestParam Long userId) {
        return userService.getAllUsers(userId);
    }

    // GET USER BY ID (Admin + Analyst)
    @GetMapping("/{id}")
    public User getUserById(@RequestParam Long userId,
                           @PathVariable Long id) {
        return userService.getUserById(userId, id);
    }

    // UPDATE USER (Admin only)
    @PutMapping("/{id}")
    public User updateUser(@RequestParam Long userId,
                           @PathVariable Long id,
                           @Valid @RequestBody UserRequestDto dto) {
        return userService.updateUser(userId, id, dto);
    }

    // DELETE USER (Admin only)
    @DeleteMapping("/{id}")
    public String deleteUser(@RequestParam Long userId,
                             @PathVariable Long id) {
        userService.deleteUser(userId, id);
        return "User deleted successfully";
    }
}