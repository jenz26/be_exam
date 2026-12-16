package com.travelplanner.dto;

import com.travelplanner.entity.Role;
import java.time.LocalDateTime;

public record UserResponse(
        Long id,
        String nome,
        String cognome,
        String email,
        Role ruolo,
        LocalDateTime dataRegistrazione,
        String immagineProfiloUrl
) {
}