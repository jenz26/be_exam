package com.travelplanner.controller;

import jakarta.validation.Valid;

import com.travelplanner.dto.AccommodationCreateRequest;
import com.travelplanner.dto.AccommodationResponse;
import com.travelplanner.entity.Accommodation;
import com.travelplanner.service.AccommodationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/trips/{tripId}/accommodations")
public class AccommodationController {

    private final AccommodationService accommodationService;

    public AccommodationController(
            AccommodationService accommodationService) {
        this.accommodationService = accommodationService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AccommodationResponse creaAlloggio(
            @PathVariable Long tripId,
            @Valid @RequestBody AccommodationCreateRequest richiesta) {

        Accommodation alloggio = this.accommodationService.creaAlloggio(
                tripId,
                richiesta.nome(),
                richiesta.struttura(),
                richiesta.checkIn(),
                richiesta.checkOut()
        );

        return creaRisposta(alloggio);
    }

    @GetMapping
    public List<AccommodationResponse> trovaAlloggi(
            @PathVariable Long tripId) {

        List<Accommodation> alloggi =
                this.accommodationService.trovaAlloggi(tripId);

        List<AccommodationResponse> risposte = new ArrayList<>();

        for (Accommodation alloggio : alloggi) {
            risposte.add(creaRisposta(alloggio));
        }

        return risposte;
    }

    private AccommodationResponse creaRisposta(Accommodation alloggio) {
        return new AccommodationResponse(
                alloggio.getId(),
                alloggio.getNome(),
                alloggio.getStruttura(),
                alloggio.getCheckIn(),
                alloggio.getCheckOut(),
                alloggio.getTrip().getId()
        );
    }

    @DeleteMapping("/{accommodationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaAlloggio(
            @PathVariable Long tripId,
            @PathVariable Long accommodationId) {

        this.accommodationService.eliminaAlloggio(tripId, accommodationId);
    }
}