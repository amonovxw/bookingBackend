package com.example.bookingproject.jwt;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;

import java.util.List;

public interface JwtService {
    String generateToken(String email, List<String> roles);

    String generateRefreshToken(String userId);

    Jws<Claims> validateToken(String token);

    String extractUserId(String token);
}
