package com.travelplanner.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

        @NotBlank(message = "Il nome è obbligatorio.")
        @Size(max = 100, message = "Il nome può contenere al massimo 100 caratteri.")
        String nome,

        @NotBlank(message = "Il cognome è obbligatorio.")
        @Size(max = 100, message = "Il cognome può contenere al massimo 100 caratteri.")
        String cognome,

        @NotBlank(message = "L'email è obbligatoria.")
        @Email(message = "L'email non è valida.")
        @Size(max = 254, message = "L'email è troppo lunga.")
        String email,

        @NotBlank(message = "La password è obbligatoria.")
        @Size(min = 8, message = "La password deve contenere almeno 8 caratteri.")
        String password
) {
}