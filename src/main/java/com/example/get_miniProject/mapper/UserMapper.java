package com.example.get_miniProject.mapper;

import com.example.get_miniProject.dto.request.UserRequest;
import com.example.get_miniProject.dto.response.UserResponse;
import com.example.get_miniProject.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    User toUser(UserRequest request);
    UserResponse toUserResponse(User user);
}
