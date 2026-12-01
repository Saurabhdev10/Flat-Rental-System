package com.rental.rentalbackend.dto;

import com.rental.rentalbackend.enums.Role;

public record AuthResponse(String token, String tokenType, String name, String email, Role role) {
}