package com.travelplanner.controller;

import com.travelplanner.dto.LoginRequest;
import com.travelplanner.dto.LoginResponse;
import com.travelplanner.dto.RegisterRequest;
import com.travelplanner.dto.UserResponse;
import com.travelplanner.entity.User;
import com.travelplanner.service.AuthService;
import com.travelplanner.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthService authService;

    public AuthController(
            UserService userService,
            AuthService authService) {
        this.userService = userService;
        this.authService = authService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse registraUtente(
            @Valid @RequestBody RegisterRequest richiesta) {

        User utente = this.userService.registraUtente(richiesta);

        return new UserResponse(
                utente.getId(),
                utente.getNome(),
                utente.getCognome(),
                utente.getEmail(),
                utente.getRuolo(),
                utente.getDataRegistrazione(),
                utente.getImmagineProfiloUrl()
        );
    }

    @PostMapping("/login")
    public LoginResponse login(
            @Valid @RequestBody LoginRequest richiesta) {
        return this.authService.login(richiesta);
    }
}