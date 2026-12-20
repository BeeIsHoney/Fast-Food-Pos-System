package org.example.restaurantpossystem;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dto.LoginRequest;
import org.example.restaurantpossystem.dto.LoginResponse;
import org.example.restaurantpossystem.service.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){


    }
}
