package com.example.get_miniProject.dto.response;

import com.example.get_miniProject.entity.Role;
import lombok.*;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE)
public class UserResponse {
    String username;
    String email;
    String fullName;
    Instant createdAt;
    Set<Role> roles;
}
