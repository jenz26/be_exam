package com.travelplanner;

import com.travelplanner.entity.Accommodation;
import com.travelplanner.entity.Excursion;
import com.travelplanner.entity.Expense;
import com.travelplanner.entity.Trip;
import com.travelplanner.entity.User;
import java.math.BigDecimal;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrenotazioniESpeseTest {

    private final User utente = new User("Anna", "Rossi", "anna@example.com", "hash-test");
    private final Trip viaggio = new Trip("Weekend a Roma", utente);
    private final LocalDate giorno = LocalDate.of(2027, 7, 10);

    @Test
    void alloggioRichiedeAlmenoUnaNotte() {
        assertThrows(IllegalArgumentException.class,
                () -> new Accommodation("Soggiorno", viaggio, "Hotel Roma", giorno, giorno));
    }

    @Test
    void escursioneRichiedeDurataPositiva() {
        assertThrows(IllegalArgumentException.class,
                () -> new Excursion("Visita guidata", viaggio, 0));
    }

    @Test
    void spesaNegativaNonValida() {
        BigDecimal importo = new BigDecimal("-5.00");
        assertThrows(IllegalArgumentException.class,
                () -> new Expense("Treno", importo, giorno, viaggio));
    }

    @Test
    void spesaConTreDecimaliNonValida() {
        BigDecimal importo = new BigDecimal("12.345");
        assertThrows(IllegalArgumentException.class,
                () -> new Expense("Treno", importo, giorno, viaggio));
    }
}
