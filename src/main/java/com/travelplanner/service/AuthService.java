package com.travelplanner.service;

import com.travelplanner.dto.LoginRequest;
import com.travelplanner.dto.LoginResponse;
import com.travelplanner.entity.User;
import com.travelplanner.exception.CredenzialiNonValideException;
import com.travelplanner.repository.UserRepository;
import com.travelplanner.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.Locale;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest richiesta) {
        String email = richiesta.email()
                .trim()
                .toLowerCase(Locale.ROOT);

        String password = richiesta.password();

        if (password.getBytes(StandardCharsets.UTF_8).length > 72) {
            throw new CredenzialiNonValideException();
        }

        User utente = this.userRepository.findByEmail(email)
                .orElseThrow(() -> new CredenzialiNonValideException());

        boolean passwordCorretta = this.passwordEncoder.matches(
                password,
                utente.getPasswordHash()
        );

        if (!passwordCorretta) {
            throw new CredenzialiNonValideException();
        }

        String token = this.jwtService.generaToken(utente);

        return new LoginResponse(
                token,
                "Bearer",
                this.jwtService.getScadenzaSecondi()
        );
    }
}