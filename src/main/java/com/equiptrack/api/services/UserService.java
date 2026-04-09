package com.equiptrack.api.services;

import com.equiptrack.api.dtos.UserRequestDTO;
import com.equiptrack.api.dtos.UserResponseDTO;
import com.equiptrack.api.entities.User;
import com.equiptrack.api.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;

    public UserResponseDTO registerUser(UserRequestDTO userRequestDTO){
        repository.findByEmail(userRequestDTO.email())
                .ifPresent(user->{
                    throw new RuntimeException("There already is a user having same email address.");
                });
        User newUser =  User
                .builder()
                .email(userRequestDTO.email())
                .firstName(userRequestDTO.firstName())
                .lastName(userRequestDTO.lastName())
                .role(userRequestDTO.role())
                .build();
        User userToSave = repository.save(newUser);

        return new UserResponseDTO(
                userToSave.getId(),
                userToSave.getEmail(),
                userToSave.getFirstName(),
                userToSave.getLastName(),
                userToSave.getRole(),
                userToSave.isActive()
        );
    }
}
