package com.example.backend.service;

import com.example.backend.dto.UserCreateDTO;
import com.example.backend.dto.UserResponseDTO;
import com.example.backend.entity.User;
import com.example.backend.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository repository, PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponseDTO create(UserCreateDTO userCreateDTO) {

        User user = new User();

        user.setPassword(passwordEncoder.encode(userCreateDTO.getPassword()));
        user.setUsername(userCreateDTO.getUsername());
        user.setRole("USER");


        User createdUser = repository.save(user);

        return new UserResponseDTO(createdUser.getId(), createdUser.getUsername(), createdUser.getRole());
    }

    public List<UserResponseDTO> findAll() {
        return repository.findAll().stream()
                .map(user -> new UserResponseDTO(user.getId(), user.getUsername(), user.getRole()))
                .toList();
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}