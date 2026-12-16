package com.travelplanner.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String descrizione;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal importo;

    private LocalDate data;

    @ManyToOne
    @JoinColumn(name = "trip_id", nullable = false)
    private Trip trip;

    protected Expense() {
    }

    public Expense(
            String descrizione,
            BigDecimal importo,
            LocalDate data,
            Trip trip) {

        if (descrizione == null || descrizione.isBlank()) {
            throw new IllegalArgumentException(
                    "La descrizione della spesa è obbligatoria."
            );
        }

        if (importo == null || importo.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "L'importo deve essere maggiore di zero."
            );
        }

        if (importo.scale() > 2) {
            throw new IllegalArgumentException(
                    "L'importo può avere al massimo due cifre decimali."
            );
        }

        if (importo.compareTo(new BigDecimal("9999999999.99")) > 0) {
            throw new IllegalArgumentException(
                    "L'importo supera il massimo consentito."
            );
        }

        if (data == null) {
            throw new IllegalArgumentException(
                    "La data della spesa è obbligatoria."
            );
        }

        if (trip == null) {
            throw new IllegalArgumentException(
                    "Il viaggio è obbligatorio."
            );
        }

        this.descrizione = descrizione;
        this.importo = importo;
        this.data = data;
        this.trip = trip;
    }

    public Long getId() {
        return this.id;
    }

    public String getDescrizione() {
        return this.descrizione;
    }

    public BigDecimal getImporto() {
        return this.importo;
    }

    public LocalDate getData() {
        return this.data;
    }

    public Trip getTrip() {
        return this.trip;
    }
}