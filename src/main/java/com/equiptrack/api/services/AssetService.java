package com.equiptrack.api.services;

import com.equiptrack.api.dtos.AssetRequestDTO;
import com.equiptrack.api.dtos.AssetResponseDTO;
import com.equiptrack.api.entities.Asset;
import com.equiptrack.api.enums.AssetStatus;
import com.equiptrack.api.repositories.AssetRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AssetService{
    private final AssetRepository repository;

    @Transactional
    public AssetResponseDTO createAsset(AssetRequestDTO request){
        repository.findBySerialNumber(request.serialNumber())
                .ifPresent(asset -> {
                    throw new RuntimeException("Asset with this serial number already exists.");
                });
            Asset assetToSave = Asset.builder()
                    .name(request.name())
                    .serialNumber(request.serialNumber())
                    .purchasePrice(request.purchasePrice())
                    .purchaseDate(request.purchaseDate())
                    .status(AssetStatus.AVAILABLE)
                    .build();
            Asset savedAsset = repository.save(assetToSave);

            return new AssetResponseDTO(
                    savedAsset.getId(),
                    savedAsset.getName(),
                    savedAsset.getSerialNumber(),
                    savedAsset.getStatus()
            );
    }
}
