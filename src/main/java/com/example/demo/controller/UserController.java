package com.example.demo.controller;


import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.UserCreationRequest;
import com.example.demo.dto.UserUpdateRequest;
import com.example.demo.entity.Users;
import com.example.demo.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    ApiResponse<Users> createUser(@RequestBody @Valid UserCreationRequest request) {
        ApiResponse response = new ApiResponse();
        response.setResult(userService.createUser(request));
        response.setCode(201);
        response.setMessage("User created successfully");
        return response;
    }

    @GetMapping
    List<Users> getUsers() {
        return userService.getAllUsers();
    }

    @GetMapping("/{userId}")
    Users getUserById(@PathVariable String userId) {
        return userService.getUserById(userId);
    }

    @PutMapping("/{userId}")
    Users updateUser(@PathVariable String userId, @RequestBody UserUpdateRequest request) {
        Users existingUser = userService.getUserById(userId);
        existingUser.setPassword(request.getPassword());

        existingUser.setFirstName(request.getFirstName());
        existingUser.setLastName(request.getLastName());
        existingUser.setDob(request.getDob());
        return userService.updateUser(  userId, request);
    }

    @DeleteMapping("/{userId}")
    Users deleteUser(@PathVariable String userId) {
        return userService.deleteUser(userId);
    }

}
