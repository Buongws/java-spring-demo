package com.example.demo.service;


import com.example.demo.dto.UserCreationRequest;
import com.example.demo.entity.Users;
import com.example.demo.exeption.AppException;
import com.example.demo.exeption.ErrorCode;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Users createUser(UserCreationRequest request) {
        if(userRepository.existsByUsername(request.getUsername())) {
           throw new AppException(ErrorCode.USER_EXISTED);
        }
        Users users = new Users();

        users.setUsername(request.getUsername());
        users.setPassword(request.getPassword());
        users.setFirstName(request.getFirstName());
        users.setLastName(request.getLastName());
        users.setDob(request.getDob());

        return userRepository.save(users);
    }


    public List<Users> getAllUsers() {
        return userRepository.findAll();
    }

    public Users getUserById(String userId) {
        return userRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Users updateUser (String UserId, UserCreationRequest request) {
        Users user = getUserById(UserId);
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setDob(request.getDob());
        return userRepository.save(user);
    }

    public Users deleteUser(String userId) {
        Users user = getUserById(userId);
        userRepository.delete(user);
        return user;
    }
}
