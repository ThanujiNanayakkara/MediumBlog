package com.example.mediumblog.controller;

import com.example.mediumblog.models.User;
import com.example.mediumblog.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "*")
public class UserController {
    
    @Autowired
    private UserService userService;
    
    @GetMapping("/native")
    public ResponseEntity<List<User>> getAllUsersNative() {
        List<User> users = userService.findAllUsersNative();
        return ResponseEntity.ok(users);
    }

}
