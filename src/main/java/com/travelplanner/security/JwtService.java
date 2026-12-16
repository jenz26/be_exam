package com.travelplanner.security;

import com.travelplanner.entity.User;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

@Service
public class JwtService {

    private final SecretKey chiave;
    private final long scadenzaSecondi;

    public JwtService(
            @Value("${jwt.secret}") String segreto,
            @Value("${jwt.expiration-seconds}") long scadenzaSecondi) {

        if (scadenzaSecondi <= 0) {
            throw new IllegalArgumentException(
                    "La durata del token deve essere positiva."
            );
        }

        this.chiave = Keys.hmacShaKeyFor(
                Decoders.BASE64.decode(segreto)
        );

        this.scadenzaSecondi = scadenzaSecondi;
    }

    public String generaToken(User utente) {
        Instant adesso = Instant.now();
        Instant scadenza = adesso.plusSeconds(this.scadenzaSecondi);

        return Jwts.builder()
                .subject(utente.getId().toString())
                .issuer("travel-planner")
                .issuedAt(Date.from(adesso))
                .expiration(Date.from(scadenza))
                .signWith(this.chiave, Jwts.SIG.HS256)
                .compact();
    }

    public long getScadenzaSecondi() {
        return this.scadenzaSecondi;
    }

    public Long verificaTokenERecuperaId(String token) {
        Claims dati = Jwts.parser()
                .verifyWith(this.chiave)
                .requireIssuer("travel-planner")
                .zip().clear().and()
                .build()
                .parseSignedClaims(token)
                .getPayload();

        if (dati.getExpiration() == null) {
            throw new IllegalArgumentException(
                    "Il token deve avere una scadenza."
            );
        }

        Long userId = Long.valueOf(dati.getSubject());

        if (userId <= 0) {
            throw new IllegalArgumentException(
                    "L'identificativo dell'utente non è valido."
            );
        }

        return userId;
    }
}