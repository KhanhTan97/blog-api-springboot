package com.example.get_miniProject.mapper;

import com.example.get_miniProject.dto.request.PermissionRequest;
import com.example.get_miniProject.dto.request.UserRequest;
import com.example.get_miniProject.dto.response.PermissionResponse;
import com.example.get_miniProject.dto.response.UserResponse;
import com.example.get_miniProject.entity.Permission;
import com.example.get_miniProject.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PermissionMapper {
    Permission toPermission(PermissionRequest request);

    PermissionResponse toPermissionResponse(Permission permission);
}
