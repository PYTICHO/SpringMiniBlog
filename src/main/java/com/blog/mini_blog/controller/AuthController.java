package com.blog.mini_blog.controller;

import com.blog.mini_blog.db.dto.AuthResponse;
import com.blog.mini_blog.db.dto.RegisterRequest;
import com.blog.mini_blog.service.AuthService;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
        @RequestBody 
        @Valid
        RegisterRequest request
    ) {
        return ResponseEntity.ok(authService.register(request));
    }
    


    // @GetMapping("/healthcheck")
    // public String healthcheck() {
    //     log.info("Healthcheck passed!");
    //     return "Healthcheck passed";
    // }

}
