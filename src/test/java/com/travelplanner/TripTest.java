package com.travelplanner;

import com.travelplanner.entity.Trip;
import com.travelplanner.entity.User;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TripTest {

    private final User utente = new User("Anna", "Rossi", "anna@example.com", "hash-test");
    private final Trip viaggio = new Trip("Weekend a Roma", utente);

    @Test
    void titoloVuotoLasciaIlTitoloPrecedente() {
        assertThrows(IllegalArgumentException.class, () -> viaggio.setTitolo("   "));
        assertEquals("Weekend a Roma", viaggio.getTitolo());
    }

    @Test
    void serveUnProprietario() {
        assertThrows(IllegalArgumentException.class, () -> new Trip("Roma", null));
    }

    @Test
    void siPuoRimuovereLaDescrizione() {
        viaggio.setDescrizione("Visita al Colosseo");
        viaggio.rimuoviDescrizione();

        assertNull(viaggio.getDescrizione());
    }

    @Test
    void ilViaggioPuoDurareUnSoloGiorno() {
        LocalDate giorno = LocalDate.of(2027, 7, 10);
        viaggio.modificaDate(giorno, giorno);

        assertEquals(giorno, viaggio.getDataInizio());
        assertEquals(giorno, viaggio.getDataFine());
    }

    @Test
    void dateInvertiteLascianoIlPeriodoPrecedente() {
        LocalDate inizio = LocalDate.of(2027, 7, 10);
        LocalDate fine = LocalDate.of(2027, 7, 15);
        viaggio.modificaDate(inizio, fine);

        assertThrows(IllegalArgumentException.class, () -> viaggio.modificaDate(fine, inizio));
        assertEquals(inizio, viaggio.getDataInizio());
        assertEquals(fine, viaggio.getDataFine());
    }
}
