package com.equiptrack.api.dtos;

import com.equiptrack.api.enums.AssetStatus;

public record AssetResponseDTO(
      Long id,
      String name,
      String serialNumber,
      AssetStatus status
) {}
