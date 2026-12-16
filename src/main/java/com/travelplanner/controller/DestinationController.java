package com.travelplanner.controller;

import jakarta.validation.Valid;

import com.travelplanner.dto.DestinationRequest;
import com.travelplanner.dto.DestinationResponse;
import com.travelplanner.entity.Destination;
import com.travelplanner.service.DestinationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.ArrayList;
import com.travelplanner.dto.MeteoResponse;
import com.travelplanner.service.MeteoService;

@RestController
@RequestMapping("/api/trips/{tripId}/destinations")
public class DestinationController {

    private final DestinationService destinationService;
    private final MeteoService meteoService;

    public DestinationController(DestinationService destinationService, MeteoService meteoService) {
        this.destinationService = destinationService;
        this.meteoService = meteoService;
    }

    @GetMapping("/{destinationId}/meteo")
    public MeteoResponse previsioni(
            @PathVariable Long tripId,
            @PathVariable Long destinationId) {
        Destination destinazione = this.destinationService.trovaDestinazione(tripId, destinationId);
        return this.meteoService.previsioni(destinazione);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DestinationResponse creaDestinazione(
            @PathVariable Long tripId,
            @Valid @RequestBody DestinationRequest richiesta) {

        Destination destinazione = this.destinationService.creaDestinazione(
                tripId,
                richiesta.citta(),
                richiesta.paese()
        );

        return creaRisposta(destinazione);
    }

    @GetMapping
    public List<DestinationResponse> trovaDestinazioni(
            @PathVariable Long tripId) {

        List<Destination> destinazioni =
                this.destinationService.trovaDestinazioni(tripId);

        List<DestinationResponse> risposte = new ArrayList<>();

        for (Destination destinazione : destinazioni) {
            risposte.add(creaRisposta(destinazione));
        }

        return risposte;
    }

    @DeleteMapping("/{destinationId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaDestinazione(
            @PathVariable Long tripId,
            @PathVariable Long destinationId) {

        this.destinationService.eliminaDestinazione(tripId, destinationId);
    }

    @PatchMapping("/{destinationId}")
    public DestinationResponse modificaDestinazione(
            @PathVariable Long tripId,
            @PathVariable Long destinationId,
            @Valid @RequestBody DestinationRequest richiesta) {

        Destination destinazione = this.destinationService.modificaDestinazione(
                tripId,
                destinationId,
                richiesta.citta(),
                richiesta.paese()
        );

        return creaRisposta(destinazione);
    }

    private DestinationResponse creaRisposta(Destination destinazione) {
        return new DestinationResponse(
                destinazione.getId(),
                destinazione.getCitta(),
                destinazione.getPaese(),
                destinazione.getTrip().getId()
        );
    }
}
