package com.travelplanner.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "activities")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Activity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @ManyToOne
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    protected Activity() {
    }

    protected Activity(String nome, Trip trip) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome dell'attività è obbligatorio.");
        }

        if (trip == null) {
            throw new IllegalArgumentException("Il viaggio è obbligatorio.");
        }

        this.nome = nome;
        this.trip = trip;
    }

    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public Trip getTrip() {
        return this.trip;
    }
}