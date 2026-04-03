package com.hrd.practicespringjwt.controller;

import com.hrd.practicespringjwt.Utils.SecurityUtils;
import com.hrd.practicespringjwt.jwt.JwtUtils;
import com.hrd.practicespringjwt.model.request.LoginRequest;
import com.hrd.practicespringjwt.model.response.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;

@RestController
@RequestMapping("/api/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final JwtUtils jwtUtils;
    private final AuthenticationManager authManager;


    @PostMapping
    public ApiResponse<String> login(@RequestBody LoginRequest request) {

        try {
            authManager.authenticate(new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword())
            );

            String token = jwtUtils.generateToken(request.getEmail());

            return ApiResponse.<String>builder()
                    .message("login successfully")
                    .status(HttpStatus.OK)
                    .timestamp(Instant.now())
                    .payload(token)
                    .build();

        } catch (Exception e) {
            System.out.println(e);
        }

        return null;
    }

    @SecurityRequirement(name = "bearerAuth")
    @PutMapping("/me")
    public String updateMe() {
        System.out.println(SecurityUtils.getCurrentEmail());
        return SecurityUtils.getCurrentEmail();
    }


}