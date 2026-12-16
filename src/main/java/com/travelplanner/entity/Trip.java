package com.travelplanner.entity;

import java.time.LocalDate;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "trips")
public class Trip {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titolo;
    private String descrizione;
    private LocalDate dataInizio;
    private LocalDate dataFine;

    @ManyToOne
    @JoinColumn(name = "proprietario_id")
    private User proprietario;

    protected Trip() {
    }

    public Trip(String titoloRicevuto, User proprietario) {
        if (proprietario == null) {
            throw new IllegalArgumentException("Il proprietario del viaggio è obbligatorio.");
        }
        this.setTitolo(titoloRicevuto);
        this.proprietario = proprietario;
    }

    public User getProprietario() {
        return this.proprietario;
    }

    public String getTitolo() {
        return this.titolo;
    }

    public void setTitolo(String nuovoTitolo) {
        if (nuovoTitolo == null || nuovoTitolo.isBlank()) {
            throw new IllegalArgumentException("Il titolo non può essere vuoto.");
        }
        this.titolo = nuovoTitolo;
    }

    public String getDescrizione() {
        return this.descrizione;
    }

    public void setDescrizione(String nuovaDescrizione) {
        if (nuovaDescrizione == null || nuovaDescrizione.isBlank()) {
            throw new IllegalArgumentException("La descrizione non può essere vuota.");
        }
        this.descrizione = nuovaDescrizione;
    }

    public void rimuoviDescrizione() {
        this.descrizione = null;
    }

    public LocalDate getDataInizio() {
        return this.dataInizio;
    }

    public LocalDate getDataFine() {
        return this.dataFine;
    }

    public Long getId() {
        return this.id;
    }

    public void modificaDate(LocalDate nuovoInizio, LocalDate nuovaFine) {
        if (nuovoInizio == null || nuovaFine == null) {
            throw new IllegalArgumentException(
                    "La data di inizio e la data di fine sono obbligatorie."
            );
        }

        if (nuovaFine.isBefore(nuovoInizio)) {
            throw new IllegalArgumentException(
                    "La data di fine non può precedere la data di inizio."
            );
        }

        this.dataInizio = nuovoInizio;
        this.dataFine = nuovaFine;
    }
}
