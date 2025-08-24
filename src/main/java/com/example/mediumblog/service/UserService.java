package com.example.mediumblog.service;

import com.example.mediumblog.models.User;
import com.example.mediumblog.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    
    @Autowired
    private UserRepository userRepository;

    // Custom repository methods
    public List<User> findAllUsersNative() {
        return userRepository.findAllUsersNative();
    }


}
