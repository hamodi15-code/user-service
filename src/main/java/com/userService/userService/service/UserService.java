package com.userService.userService.service;

import com.userService.userService.dto.UserRequestDTO;
import com.userService.userService.dto.UserResponseDTO;
import com.userService.userService.model.User;

import java.util.List;

public interface UserService {
    UserResponseDTO getUserById(Long id);

    List<UserResponseDTO> getAllUsers();

    UserResponseDTO createUser(UserRequestDTO request);

    void updateUser(Long id, UserRequestDTO request);

    void deleteUser(Long id);
}
