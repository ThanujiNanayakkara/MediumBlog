package com.example.mediumblog.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value ="/backend/blog")
public class TestController {

    @GetMapping("/topics")
    public ResponseEntity<List<String>> getTopics() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String userId = authentication.getName();
        List<String> topics = new ArrayList<>();
        topics.add("Blog1");
        return ResponseEntity.ok(topics);
    }
}
