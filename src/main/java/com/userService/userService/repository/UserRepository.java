package com.userService.userService.repository;

import com.userService.userService.model.User;

import java.util.List;

public interface UserRepository {
    User getUserById(Long id) ;
    List<User> getAllUsers();
    Long createUser (User user);
    void updateUser (User user, Long id);
    void deleteUser (Long id);
}
