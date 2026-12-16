package com.travelplanner.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "transports")
public class Transport extends Activity {

    private String mezzo;

    protected Transport() {
    }

    public Transport(String nome, Trip trip, String mezzo) {
        super(nome, trip);

        if (mezzo == null || mezzo.isBlank()) {
            throw new IllegalArgumentException(
                    "Il mezzo di trasporto è obbligatorio."
            );
        }

        this.mezzo = mezzo;
    }

    public String getMezzo() {
        return this.mezzo;
    }
}