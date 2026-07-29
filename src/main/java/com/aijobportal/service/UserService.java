package com.aijobportal.service;

import com.aijobportal.dto.LoginRequest;
import com.aijobportal.dto.RegisterRequest;
import com.aijobportal.entity.Role;
import com.aijobportal.entity.User;
import com.aijobportal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public String register(RegisterRequest request) {
        if (userRepository.findByEmail(request.getEmail()).isPresent()) {
            return "Email already exists!";
        }

        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setPhone(request.getPhone());

        try {
            user.setRole(Role.valueOf(request.getRole().toUpperCase()));
        } catch (Exception e) {
            return "Invalid Role! Use STUDENT, RECRUITER or ADMIN";
        }

        userRepository.save(user);
        return "User Registered Successfully!";
    }

    public String login(LoginRequest request) {
        var userOptional = userRepository.findByEmail(request.getEmail());

        if (userOptional.isEmpty()) {
            return "Email not found!";
        }

        User user = userOptional.get();

        if (!user.getPassword().equals(request.getPassword())) {
            return "Invalid password!";
        }

        if (!user.getRole().name().equalsIgnoreCase(request.getRole())) {
            return "Invalid role selected!";
        }

        return "Login Successful! Welcome " + user.getFullName() + " (" + user.getRole() + ")";
    }
}