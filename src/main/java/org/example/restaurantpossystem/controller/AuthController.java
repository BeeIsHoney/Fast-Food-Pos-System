package org.example.restaurantpossystem.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.restaurantpossystem.dto.LoginRequest;
import org.example.restaurantpossystem.dto.LoginResponse;
import org.example.restaurantpossystem.entity.Role;
import org.example.restaurantpossystem.service.AuthService;
import org.example.restaurantpossystem.service.JwtService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final JwtService jwtService;

    @GetMapping("/csrf")
    public CsrfToken csrfToken(CsrfToken token){
        return token;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest loginRequest){

        Authentication staff = authService.login(loginRequest);

        Role role = staff.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .filter(authority -> authority.startsWith("ROLE_"))
                .map(authority -> Role.valueOf(authority.substring("ROLE_".length())))
                .findFirst()
                .orElseThrow(() -> new IllegalStateException("Authenticated has no role"));

        var token = jwtService.generateAccessToken(staff.getName(),role);
        return ResponseEntity.ok(new LoginResponse(staff.getName(),role,token));
    }
}
