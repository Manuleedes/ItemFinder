package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    User saveUser(User user);
    List<User> getAllUsers();
    Optional<User> getUserById(Long id);
    Optional<User> updateUser(Long id, User user);
    boolean deleteUser(Long id);
}
