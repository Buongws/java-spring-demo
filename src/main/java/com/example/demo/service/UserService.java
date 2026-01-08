package com.example.demo.service;


import com.example.demo.dto.UserCreationRequest;
import com.example.demo.dto.UserUpdateRequest;
import com.example.demo.entity.Users;
import com.example.demo.exeption.AppException;
import com.example.demo.exeption.ErrorCode;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

    public Users createUser(UserCreationRequest request) {

        Users users = new Users();

        if(userRepository.existsByUsername(request.getUsername())) {
            throw new AppException(ErrorCode.USER_EXISTED);
        }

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

    public Users updateUser(String userId, UserUpdateRequest request) {
        Users user = getUserById(userId);

        user.setPassword(request.getPassword());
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
