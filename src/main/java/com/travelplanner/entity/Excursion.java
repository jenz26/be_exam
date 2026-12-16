package com.travelplanner.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "excursions")
public class Excursion extends Activity {

    private Integer durataMinuti;

    protected Excursion() {
    }

    public Excursion(String nome, Trip trip, Integer durataMinuti) {
        super(nome, trip);

        if (durataMinuti == null || durataMinuti <= 0) {
            throw new IllegalArgumentException(
                    "La durata dell'escursione deve essere maggiore di zero."
            );
        }

        this.durataMinuti = durataMinuti;
    }

    public Integer getDurataMinuti() {
        return this.durataMinuti;
    }
}