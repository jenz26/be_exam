package com.travelplanner.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome;

    @Column(nullable = false)
    private String cognome;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role ruolo;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dataRegistrazione;

    @Column(length = 2048)
    private String immagineProfiloUrl;

    protected User() {
    }

    public User(
            String nome,
            String cognome,
            String email,
            String passwordHash) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Il nome è obbligatorio.");
        }

        if (cognome == null || cognome.isBlank()) {
            throw new IllegalArgumentException("Il cognome è obbligatorio.");
        }

        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("L'email è obbligatoria.");
        }

        if (passwordHash == null || passwordHash.isBlank()) {
            throw new IllegalArgumentException("La password protetta è obbligatoria.");
        }

        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.passwordHash = passwordHash;
        this.ruolo = Role.USER;
        this.dataRegistrazione = LocalDateTime.now();
    }

    public Long getId() {
        return this.id;
    }

    public String getNome() {
        return this.nome;
    }

    public String getCognome() {
        return this.cognome;
    }

    public String getEmail() {
        return this.email;
    }

    public String getPasswordHash() {
        return this.passwordHash;
    }

    public Role getRuolo() {
        return this.ruolo;
    }

    public LocalDateTime getDataRegistrazione() {
        return this.dataRegistrazione;
    }

    public String getImmagineProfiloUrl() {
        return this.immagineProfiloUrl;
    }

    public void setImmagineProfiloUrl(String url) {
        if (url == null || !url.startsWith("https://") || url.length() > 2048) {
            throw new IllegalArgumentException("L'URL della foto non è valido.");
        }
        this.immagineProfiloUrl = url;
    }
}
