package com.padma_shree.finance_backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.padma_shree.finance_backend.dto.UserRequestDto;
import com.padma_shree.finance_backend.entity.User;
import com.padma_shree.finance_backend.entity.enums.Role;
import com.padma_shree.finance_backend.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    //  Helper method
    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    // CREATE USER (Admin only)
    public User createUser(Long userId, UserRequestDto dto) {

    	// If no users exist → allow first user creation
    	if (userRepository.count() == 0) {
    	    User user = new User();
    	    user.setName(dto.getName());
    	    user.setEmail(dto.getEmail());
    	    user.setRole(dto.getRole());
    	    user.setStatus(dto.getStatus());
    	    return userRepository.save(user);
    	}

    	 // ✅ RBAC for next users
        User currentUser = getUserOrThrow(userId);

        if (currentUser.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        // ✅ Create NEW user (IMPORTANT)
        User newUser = new User();
        newUser.setName(dto.getName());
        newUser.setEmail(dto.getEmail());
        newUser.setRole(dto.getRole());
        newUser.setStatus(dto.getStatus());

        return userRepository.save(newUser);
    }

    //  UPDATE USER (Admin only)
    public User updateUser(Long userId, Long id, UserRequestDto dto) {

        User currentUser = getUserOrThrow(userId);

        if (currentUser.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setStatus(dto.getStatus());

        return userRepository.save(user);
    }

    //  GET ALL USERS (Admin + Analyst)
    public List<User> getAllUsers(Long userId) {

        User currentUser = getUserOrThrow(userId);

        if (currentUser.getRole() == Role.VIEWER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        return userRepository.findAll();
    }

    // GET USER BY ID (Admin + Analyst)
    public User getUserById(Long userId, Long id) {

        User currentUser = getUserOrThrow(userId);

        if (currentUser.getRole() == Role.VIEWER) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        return userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    }

    //  DELETE USER (Admin only)
    public void deleteUser(Long userId, Long id) {

        User currentUser = getUserOrThrow(userId);

        if (currentUser.getRole() != Role.ADMIN) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access Denied");
        }

        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        userRepository.deleteById(id);
    }
}