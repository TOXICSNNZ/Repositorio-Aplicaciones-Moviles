package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Registramos usando los mismos campos que la app Android
    public User register(String name,
                         String email,
                         String password,
                         String address,
                         String photoUri) {

        User user = User.builder()
                // Para Spring Security usaremos el correo como username
                .username(email)
                .password(passwordEncoder.encode(password))
                .name(name)
                .email(email)
                .address(address)
                .photoUri(photoUri)
                .build();

        return userRepository.save(user);
    }

    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
