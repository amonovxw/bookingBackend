package com.example.bookingproject.data;

import com.example.bookingproject.entity.Role;
import com.example.bookingproject.entity.User;
import com.example.bookingproject.repository.RoleRepository;
import com.example.bookingproject.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.List;


@Configuration
@RequiredArgsConstructor
public class Loader implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) throws Exception {


        List<Role> all = roleRepository.findAll();
        if (all.isEmpty()) {
            List<Role> roles = List.of(
                    Role.builder()
                            .roleName("ROLE_ADMIN")
                            .build(),
                    Role.builder()
                            .roleName("ROLE_USER")
                            .build()
            );
            roleRepository.saveAll(roles);
        }


        if (userRepository.findAll().isEmpty()) {
            Role roleAdmin = roleRepository.findByRoleName("ROLE_ADMIN").orElseThrow();
            Role roleUser = roleRepository.findByRoleName("ROLE_USER").orElseThrow();

            User admin = User.builder()
                    .email("firdavs@gmail.com")
                    .phone("+998500065852")
                    .fullName("Amonov Firdavs")
                    .password(passwordEncoder.encode("root123"))
                    .roles(List.of(roleAdmin))
                    .build();


            User user = User.builder()
                    .email("user@gmail.com")
                    .phone("+998931409997")
                    .fullName("User")
                    .password(passwordEncoder.encode("user123"))
                    .roles(List.of(roleUser))
                    .build();
            userRepository.saveAll(List.of(admin, user));
        }

    }
}
