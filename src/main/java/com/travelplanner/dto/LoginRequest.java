package com.travelplanner.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginRequest(

        @NotBlank(message = "L'email è obbligatoria.")
        @Email(message = "L'email non è valida.")
        @Size(max = 254, message = "L'email è troppo lunga.")
        String email,

        @NotBlank(message = "La password è obbligatoria.")
        String password
) {
}