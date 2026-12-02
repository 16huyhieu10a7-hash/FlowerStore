package com.flowerstore.service;

import com.flowerstore.entity.User;

import java.util.List;
import java.util.Optional;

public interface UserService {
    Optional<User> login(String email, String password);
    User register(User user);
    boolean changePassword(Long userId, String oldPassword, String newPassword);
    Optional<User> findById(Long id);
    Optional<User> findByEmail(String email);
    User save(User user);
    boolean existsByEmail(String email);
    boolean existsByEmailAndIdNot(String email, Long id);
    List<User> findAll();
}
