package com.flowerstore.service.impl;

import com.flowerstore.entity.User;
import com.flowerstore.entity.enums.Role;
import com.flowerstore.repository.UserRepository;
import com.flowerstore.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public Optional<User> login(String email, String password) {
        if (email == null || password == null) {
            return Optional.empty();
        }
        return userRepository.findByEmail(email.trim())
                .filter(user -> Boolean.TRUE.equals(user.getActive()))
                .filter(user -> user.getPassword().equals(password));
    }

    @Override
    public User register(User user) {
        user.setRole(Role.USER);
        user.setActive(true);
        if (user.getTotalSpent() == null) {
            user.setTotalSpent(BigDecimal.ZERO);
        }
        return userRepository.save(user);
    }

    @Override
    public boolean changePassword(Long userId, String oldPassword, String newPassword) {
        Optional<User> opt = userRepository.findById(userId);
        if (opt.isEmpty()) {
            return false;
        }
        User user = opt.get();
        if (!user.getPassword().equals(oldPassword)) {
            return false;
        }
        user.setPassword(newPassword);
        userRepository.save(user);
        return true;
    }

    @Override
    public Optional<User> findById(Long id) {
        return userRepository.findById(id);
    }

    @Override
    public Optional<User> findByEmail(String email) {
        if (email == null) {
            return Optional.empty();
        }
        return userRepository.findByEmail(email.trim());
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public boolean existsByEmail(String email) {
        if (email == null) {
            return false;
        }
        return userRepository.existsByEmail(email.trim());
    }

    @Override
    public boolean existsByEmailAndIdNot(String email, Long id) {
        return userRepository.existsByEmailAndIdNot(email.trim(), id);
    }

    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }
}
