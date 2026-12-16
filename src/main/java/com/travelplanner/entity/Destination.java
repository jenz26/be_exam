package com.travelplanner.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "destinations")
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String citta;
    private String paese;

    @ManyToOne
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    protected Destination() {
    }

    public Destination(String citta, String paese, Trip trip) {
        if (trip == null) {
            throw new IllegalArgumentException("Il viaggio è obbligatorio.");
        }

        this.modificaDati(citta, paese);
        this.trip = trip;
    }

    public Long getId() {
        return this.id;
    }

    public String getCitta() {
        return this.citta;
    }

    public String getPaese() {
        return this.paese;
    }

    public Trip getTrip() {
        return this.trip;
    }

    public void modificaDati(String nuovaCitta, String nuovoPaese) {
        if (nuovaCitta == null || nuovaCitta.isBlank()) {
            throw new IllegalArgumentException("La città è obbligatoria.");
        }

        if (nuovoPaese == null || nuovoPaese.isBlank()) {
            throw new IllegalArgumentException("Il paese è obbligatorio.");
        }

        this.citta = nuovaCitta;
        this.paese = nuovoPaese;
    }
}