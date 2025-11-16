package com.example.get_miniProject.repo;

import com.example.get_miniProject.entity.Permission;
import com.example.get_miniProject.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PermissionRepo extends JpaRepository<Permission,String> {
}
