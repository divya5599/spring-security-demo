package com.example.springseciuritydemo.service;

import com.example.springseciuritydemo.entity.User;
import com.example.springseciuritydemo.repository.UserRepository;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User registerUser(String name, String email, String password) {

        if (userRepository.existsByEmail(email)) {
            throw new IllegalArgumentException("Email already registered");
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(password));

        return userRepository.save(user);
    }

    public boolean authenticateUser(String email, String password) {

        Optional<User> user = userRepository.findByEmail(email);

        return user.filter(u ->
                u.isEnabled()
                        && passwordEncoder.matches(
                        password, u.getPasswordHash())
        ).isPresent();
    }
}