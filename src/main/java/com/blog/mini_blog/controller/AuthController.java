package com.blog.mini_blog.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @GetMapping("/healthcheck")
    public String healthcheck() {
        log.info("Healthcheck passed!");
        return "Healthcheck passed";
    }

}
