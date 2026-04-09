package com.equiptrack.api.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record AssetRequestDTO(
        @NotBlank
        String name,
        @NotBlank
        String serialNumber,
        @NotNull
        BigDecimal purchasePrice,
        @NotNull
        LocalDate purchaseDate
) {}
