package com.rental.rentalbackend.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

import com.rental.rentalbackend.dto.AuthResponse;
import com.rental.rentalbackend.dto.LoginRequest;
import com.rental.rentalbackend.entity.User;
import com.rental.rentalbackend.repository.UserRepository;
import com.rental.rentalbackend.security.JwtService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@RequiredArgsConstructor
@Slf4j
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password()));

        User user = userRepository.findByEmail(request.email()).orElseThrow();
        String token = jwtService.generateToken(user.getEmail(), user.getRole());
        log.info("User logged in: {} ({})", user.getEmail(), user.getRole());

        return new AuthResponse(token, "Bearer", user.getName(), user.getEmail(), user.getRole());
    }
}