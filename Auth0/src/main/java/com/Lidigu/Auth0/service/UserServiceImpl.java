package com.Lidigu.Auth0.service;

import com.Lidigu.Auth0.entity.Role;
import com.Lidigu.Auth0.entity.User;
import com.Lidigu.Auth0.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    @Autowired
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public User saveUser(User user) {
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        if (user.getRole() == null) {
            user.setRole(Role.USER);
        }
        return repository.save(user);
    }

    @Override
    public List<User> getAllUsers() {
        return repository.findAll();
    }

    @Override
    public Optional<User> getUserById(Long id) {
        return repository.findById(id);
    }

    @Override
    public Optional<User> updateUser(Long id, User userDetails) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String currentUserEmail = auth.getName();
        User currentUser = repository.findByEmailId(currentUserEmail)
                .orElseThrow(() -> new RuntimeException("Authenticated user not found"));

        return repository.findById(id)
                .map(existingUser -> {
                    if (currentUser.getRole() != Role.ADMIN && existingUser.getId() != currentUser.getId()) {
                        throw new SecurityException("Access denied: you can only update your own profile.");
                    }
                    if (currentUser.getRole() == Role.ADMIN && userDetails.getRole() != null) {
                        existingUser.setRole(userDetails.getRole());
                    }
                    existingUser.setFirstName(userDetails.getFirstName());
                    existingUser.setLastName(userDetails.getLastName());
                    existingUser.setEmailId(userDetails.getEmailId());

                    if (userDetails.getPassword() != null && !userDetails.getPassword().isEmpty()) {
                        existingUser.setPassword(passwordEncoder.encode(userDetails.getPassword()));
                    }

                    return repository.save(existingUser);
                });
    }

    @Override
    public boolean deleteUser(Long id) {
        return repository.findById(id).map(user -> {
            repository.delete(user);
            return true;
        }).orElse(false);
    }

}
