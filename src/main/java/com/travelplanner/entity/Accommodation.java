package com.travelplanner.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import java.time.LocalDate;

@Entity
@Table(name = "accommodations")
public class Accommodation extends Activity {

    private String struttura;
    private LocalDate checkIn;
    private LocalDate checkOut;

    protected Accommodation() {
    }

    public Accommodation(
            String nome,
            Trip trip,
            String struttura,
            LocalDate checkIn,
            LocalDate checkOut) {

        super(nome, trip);

        if (struttura == null || struttura.isBlank()) {
            throw new IllegalArgumentException(
                    "Il nome della struttura è obbligatorio."
            );
        }

        if (checkIn == null || checkOut == null) {
            throw new IllegalArgumentException(
                    "Check-in e check-out sono obbligatori."
            );
        }

        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException(
                    "Il check-out deve essere successivo al check-in."
            );
        }

        this.struttura = struttura;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    public String getStruttura() {
        return this.struttura;
    }

    public LocalDate getCheckIn() {
        return this.checkIn;
    }

    public LocalDate getCheckOut() {
        return this.checkOut;
    }
}