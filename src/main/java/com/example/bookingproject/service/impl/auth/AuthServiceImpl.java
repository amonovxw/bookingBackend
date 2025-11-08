package com.example.bookingproject.service.impl.auth;

import com.example.bookingproject.dto.LoginDto;
import com.example.bookingproject.dto.LoginResponseDto;
import com.example.bookingproject.dto.RegisterDto;
import com.example.bookingproject.entity.Role;
import com.example.bookingproject.entity.User;
import com.example.bookingproject.jwt.JwtService;
import com.example.bookingproject.repository.RoleRepository;
import com.example.bookingproject.repository.UserRepository;
import com.example.bookingproject.service.service.auth.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    @Override
    public ResponseEntity<?> login(LoginDto loginDto) {
        if (loginDto.getEmail() == null || loginDto.getEmail().isEmpty()) {
            return ResponseEntity.badRequest().body("Email is required");
        }

        if (loginDto.getPassword() == null || loginDto.getPassword().isEmpty()) {
            return ResponseEntity.badRequest().body("Password is required");
        }

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginDto.getEmail(), loginDto.getPassword())
        );

        Optional<User> optionalUser = userRepository.findByEmail(loginDto.getEmail());
        if (optionalUser.isEmpty()) {
            return ResponseEntity.badRequest().body("User not found");
        }

        User user = optionalUser.get();
        List<String> roles = user.getRoles().stream()
                .map(Role::getRoleName)
                .collect(Collectors.toList());

        String accessToken = jwtService.generateToken(user.getEmail(), roles);
        String refreshToken = jwtService.generateRefreshToken(user.getEmail());


        LoginResponseDto loginResponseDto = new LoginResponseDto(
                accessToken,
                refreshToken,
                user.getFullName(),
                user.getEmail(),
                user.getPhone(),
                roles
        );

        return ResponseEntity.ok(loginResponseDto);
    }

    @Override
    public ResponseEntity<?> register(RegisterDto registerDto) {
        if (registerDto.getEmail() == null || registerDto.getPassword() == null
                || registerDto.getPhone() == null || registerDto.getFullName() == null
        ) {
            return ResponseEntity.badRequest().body("Email or password is required");
        }

        Optional<User> byEmail = userRepository.findByEmail(registerDto.getEmail());
        if (byEmail.isPresent()) {
            return new ResponseEntity<>("Email already in use", HttpStatus.CONFLICT);
        }

        User user = new User();
        user.setFullName(registerDto.getFullName());
        user.setEmail(registerDto.getEmail());
        user.setPhone(registerDto.getPhone());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));

        Role roleUser = roleRepository.findByRoleName("ROLE_USER").orElseThrow(() -> new RuntimeException("Role not found"));
        user.setRoles(List.of(roleUser));
        userRepository.save(user);

        List<String> roles = user.getRoles().stream()
                .map(Role::getRoleName)
                .collect(Collectors.toList());

        String accessToken = jwtService.generateToken(user.getEmail(), roles);
        String refreshToken = jwtService.generateRefreshToken(user.getEmail());

        LoginResponseDto loginResponseDto = new LoginResponseDto(
                accessToken,
                refreshToken,
                user.getFullName(),
                user.getPhone(),
                user.getPassword(),
                roles
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(loginResponseDto);
    }
}
