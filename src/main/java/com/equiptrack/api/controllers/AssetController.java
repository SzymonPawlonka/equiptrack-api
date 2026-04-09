package com.equiptrack.api.controllers;

import com.equiptrack.api.dtos.AssetRequestDTO;
import com.equiptrack.api.dtos.AssetResponseDTO;
import com.equiptrack.api.services.AssetService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/assets")
@RequiredArgsConstructor
@RestController
public class AssetController {

    private final AssetService assetService;

    @PostMapping
    public ResponseEntity<AssetResponseDTO> createAsset(@Valid @RequestBody AssetRequestDTO assetRequestDTO){
        return new ResponseEntity<>(assetService.createAsset(assetRequestDTO)
                , HttpStatus.CREATED);
    }
}
