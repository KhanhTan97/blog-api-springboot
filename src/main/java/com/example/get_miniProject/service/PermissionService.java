package com.example.get_miniProject.service;

import com.example.get_miniProject.dto.request.PermissionRequest;
import com.example.get_miniProject.dto.request.UserRequest;
import com.example.get_miniProject.dto.response.PermissionResponse;
import com.example.get_miniProject.dto.response.UserResponse;
import com.example.get_miniProject.entity.Permission;
import com.example.get_miniProject.entity.User;
import com.example.get_miniProject.mapper.PermissionMapper;
import com.example.get_miniProject.mapper.UserMapper;
import com.example.get_miniProject.repo.PermissionRepo;
import com.example.get_miniProject.repo.UserRepo;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class PermissionService {
    PermissionRepo permissionRepo;
    PermissionMapper permissionMapper;

    PermissionResponse create(PermissionRequest request) {
        Permission permission = permissionMapper.toPermission(request);
        permission = permissionRepo.save(permission);

        return  permissionMapper.toPermissionResponse(permission);
    }

    List<PermissionResponse> getAll() {
        var permissions = permissionRepo.findAll();
        return permissions.stream().map(permissionMapper::toPermissionResponse).toList();
    }
}
