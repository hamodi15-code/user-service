package com.userService.userService.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.userService.userService.dto.UserRequestDTO;
import com.userService.userService.dto.UserResponseDTO;
import com.userService.userService.model.User;
import com.userService.userService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;



import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    UserRepository userRepository;

    RestTemplate restTemplate = new RestTemplate();

    @Value("${services.poll.base-url}")
    private String pollServiceBaseUrl;

    @Override
    public UserResponseDTO getUserById(Long id)  {
        User user = userRepository.getUserById(id);
        if (user == null) {
            return null;
        }
        return mapToResponse(user);
    }

    @Override
    public List<UserResponseDTO> getAllUsers() {
        return userRepository.getAllUsers()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    @Override
    public UserResponseDTO createUser(UserRequestDTO request) {

        User user = new User(
                null,
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getAge(),
                request.getAddress(),
                new Date()
        );

        Long id = userRepository.createUser(user);
        user = userRepository.getUserById(id);

        return mapToResponse(user);
    }

    @Override
    public void updateUser(Long id, UserRequestDTO request) {

        User existingUser = userRepository.getUserById(id);
        if (existingUser == null) {
            return;
        }

        User updatedUser = new User(
                id,
                request.getFirstName(),
                request.getLastName(),
                request.getEmail(),
                request.getAge(),
                request.getAddress(),
                existingUser.getJoinDate()
        );

        userRepository.updateUser(updatedUser, id);
    }

    @Override
    public void deleteUser(Long id) {

        userRepository.deleteUser(id);

        try {
            restTemplate.delete(
                    pollServiceBaseUrl + "/api/answers/user/" + id
            );
        } catch (Exception e) {
            System.out.println("Warning: Failed to notify poll service about user deletion");
        }
    }


    // mapper between user and userResponse
    private UserResponseDTO mapToResponse(User user) {
        return new UserResponseDTO(
                user.getId(),
                user.getFirstName(),
                user.getLastName(),
                user.getEmail(),
                user.getAge(),
                user.getAddress(),
                user.getJoinDate()
        );
    }
}
