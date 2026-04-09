package com.equiptrack.api.controllers;

import com.equiptrack.api.dtos.UserRequestDTO;
import com.equiptrack.api.dtos.UserResponseDTO;
import com.equiptrack.api.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/api/users")
@RequiredArgsConstructor
@RestController
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> registerUser(@Valid @RequestBody UserRequestDTO userRequestDTO){
        return new ResponseEntity<>(userService.registerUser(userRequestDTO)
                , HttpStatus.CREATED);
    }
}
