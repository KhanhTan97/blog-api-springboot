package com.example.get_miniProject.configuration;

import com.example.get_miniProject.entity.User;
import com.example.get_miniProject.enums.Role;
import com.example.get_miniProject.repo.UserRepo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashSet;

@Slf4j
@Configuration
public class ApplicationInitConfig {

    @Bean
    ApplicationRunner applicationRunner(UserRepo userRepo) {
        return args -> {
            if(userRepo.findByUsername("admin").isEmpty()){
                var roles = new HashSet<String>();
                roles.add(Role.ADMIN.name());

                User user = User.builder()
                        .username("admin")
                        .fullName("ADMIN")
                        .password("123")
//                        .roles(roles)
                        .build();

                userRepo.save(user);
                log.warn("Admin account had been created!");
            }

        };
    }
}
