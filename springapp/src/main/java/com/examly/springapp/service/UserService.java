package com.examly.springapp.service;

import com.examly.springapp.dto.UserRequestDTO;
import com.examly.springapp.dto.UserResponseDTO;

import java.util.List;

public interface UserService {

    UserResponseDTO createUser(UserRequestDTO request);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO getUserById(Long id);

    UserResponseDTO updateUser(Long id, UserRequestDTO request);

    void deleteUser(Long id);

    UserResponseDTO getProfile(String email);

    UserResponseDTO updateProfile(String email, UserRequestDTO request);

    void deleteAccount(String email);
}
