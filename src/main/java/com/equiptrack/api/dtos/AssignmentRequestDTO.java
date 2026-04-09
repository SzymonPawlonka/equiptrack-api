package com.equiptrack.api.dtos;

import com.equiptrack.api.entities.Asset;
import com.equiptrack.api.entities.User;
import jakarta.validation.constraints.NotNull;

public record AssignmentRequestDTO(
        @NotNull
    Long userId,
        @NotNull
    Long assetId
) { }
