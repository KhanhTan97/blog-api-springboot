package com.example.get_miniProject.service;

import com.example.get_miniProject.dto.request.UserRequest;
import com.example.get_miniProject.dto.response.UserResponse;
import com.example.get_miniProject.entity.User;
import com.example.get_miniProject.enums.Role;
import com.example.get_miniProject.mapper.UserMapper;
import com.example.get_miniProject.repo.UserRepo;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
    UserRepo userRepo;
    UserMapper userMapper;

    public UserResponse createUser(UserRequest request) {
        if(userRepo.existsByUsername(request.getUsername()))
            throw new RuntimeException("User existed");

        User user = userMapper.toUser(request);

//        HashSet<String> roles = new HashSet<>();
//        roles.add(Role.USER.name());
//        user.setRoles(roles);

        userRepo.save(user);

        return userMapper.toUserResponse(user);
    }

    public List<String> getAllUsernames() {
        return userRepo.findAllUsernames();
    }

    public long getTotalUsers() {
        return userRepo.count();
    }
}
