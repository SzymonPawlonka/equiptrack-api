package com.equiptrack.api.dtos;

import com.equiptrack.api.enums.UserRole;

public record UserResponseDTO(
        Long id,
        String email,
        String first_name,
        String last_name,
        UserRole role,
        boolean isActive
) {}
