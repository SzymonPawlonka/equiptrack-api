package com.equiptrack.api.dtos;

import java.time.LocalDateTime;

public record AssignmentResponseDTO(
        Long id,
        String userEmail,
        String fullName,
        String assetName,
        String serialNumber,
        LocalDateTime assignedAt
) { }
