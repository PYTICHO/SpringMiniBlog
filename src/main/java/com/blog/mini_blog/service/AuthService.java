package com.blog.mini_blog.service;

import java.time.LocalDateTime;

import com.blog.mini_blog.db.dto.AuthResponse;
import com.blog.mini_blog.db.dto.RegisterRequest;
import com.blog.mini_blog.db.entity.UserEntity;
import com.blog.mini_blog.db.repository.UserRepository;
import com.blog.mini_blog.exception.UserAlreadyExistsException;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;

    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.email())) {
            throw new UserAlreadyExistsException("Email уже занят");
        }

        if (userRepository.existsByUsername(request.username())) {
            throw new UserAlreadyExistsException("Username уже занят");
        }

        UserEntity newUser = UserEntity.builder()
                                .username(request.username())
                                .email(request.email())
                                .createdAt(LocalDateTime.now())
                                // .passwordHash(...)
                                .build();

        userRepository.save(newUser);

        String token = jwtService.generateToken(newUser.getEmail());

        return new AuthResponse(token);
    }
}
