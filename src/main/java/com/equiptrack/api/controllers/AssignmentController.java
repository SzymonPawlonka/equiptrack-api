package com.equiptrack.api.controllers;

import com.equiptrack.api.dtos.AssignmentRequestDTO;
import com.equiptrack.api.dtos.AssignmentResponseDTO;
import com.equiptrack.api.services.AssignmentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/assignments")
@RequiredArgsConstructor
@RestController
public class AssignmentController {

    private final AssignmentService assignmentService;

    @PostMapping
    ResponseEntity<AssignmentResponseDTO> assignAsset(@Valid @RequestBody AssignmentRequestDTO assignmentRequestDTO){
        return new ResponseEntity<>(assignmentService.createAssignment(assignmentRequestDTO)
                , HttpStatus.CREATED);
    }
}
