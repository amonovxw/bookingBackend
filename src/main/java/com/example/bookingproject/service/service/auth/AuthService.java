package com.example.bookingproject.service.service.auth;

import com.example.bookingproject.dto.LoginDto;
import com.example.bookingproject.dto.RegisterDto;
import org.springframework.http.ResponseEntity;

public interface AuthService {
    ResponseEntity<?> login(LoginDto loginDto);

    ResponseEntity<?> register(RegisterDto registerDto);
}
