package com.example.get_miniProject.controller;

import com.example.get_miniProject.dto.request.UserRequest;
import com.example.get_miniProject.dto.response.UserResponse;
import com.example.get_miniProject.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
@RequestMapping("/user")
public class UserController {
    final UserService userService;

    @PostMapping("/create")
    UserResponse createUser(@RequestBody UserRequest request) {
        return userService.createUser(request);
    }

    @GetMapping("/total/usernames")
    public ResponseEntity<List<String>> getAllUsernames() {
        List<String> usernames =  userService.getAllUsernames();
        return ResponseEntity.ok(usernames);
    }

    @GetMapping("/total")
    public ResponseEntity<Map<String, Object>> getTotalUsers() {
        long total = userService.getTotalUsers();

        Map<String, Object> response = new HashMap<>();
        response.put("totalAccounts", total);

        return ResponseEntity.ok(response);
    }
}
