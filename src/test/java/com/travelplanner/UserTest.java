package com.travelplanner;

import com.travelplanner.entity.User;
import com.travelplanner.entity.Role;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    private final User utente = new User("Anna", "Rossi", "anna@example.com", "hash-test");

    @Test
    void nuovoUtenteHaRuoloUser() {
        assertEquals(Role.USER, utente.getRuolo());
    }

    @Test
    void fotoNonSicuraLasciaLaFotoPrecedente() {
        String foto = "https://example.com/foto.png";
        utente.setImmagineProfiloUrl(foto);

        assertThrows(IllegalArgumentException.class,
                () -> utente.setImmagineProfiloUrl("http://example.com/altra.png"));
        assertEquals(foto, utente.getImmagineProfiloUrl());
    }
}
