package com.travelplanner.controller;

import jakarta.validation.Valid;

import com.travelplanner.service.TripService;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.travelplanner.dto.TripCreateRequest;
import com.travelplanner.dto.TripResponse;
import com.travelplanner.entity.Trip;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import java.util.List;
import java.util.ArrayList;
import org.springframework.web.bind.annotation.PatchMapping;
import com.travelplanner.dto.TripUpdateRequest;
import org.springframework.web.bind.annotation.DeleteMapping;
import com.travelplanner.dto.TripDescrizioneRequest;
import com.travelplanner.dto.TripDateRequest;

@RestController
@RequestMapping("/api/trips")

public class TripController {
    private final TripService tripService;

    public TripController(TripService tripService) {
        this.tripService = tripService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TripResponse creaViaggio(@Valid @RequestBody TripCreateRequest richiesta) {
        Trip viaggioSalvato = this.tripService.creaViaggio(
                richiesta.titolo(),
                richiesta.descrizione()
        );

        return creaRisposta(viaggioSalvato);
    }

    @GetMapping("/{id}")
    public TripResponse trovaViaggio(@PathVariable Long id) {
        Trip viaggio = this.tripService.trovaViaggio(id);

        return creaRisposta(viaggio);
    }


    @GetMapping
    public List<TripResponse> trovaTuttiViaggi() {
        List<Trip> viaggi = this.tripService.trovaTuttiViaggi();
        List<TripResponse> risposte = new ArrayList<>();

        for (Trip viaggio : viaggi) {
            risposte.add(creaRisposta(viaggio));
        }

        return risposte;
    }

    @PatchMapping("/{id}")
    public TripResponse modificaTitolo(
            @PathVariable Long id,
            @Valid @RequestBody TripUpdateRequest richiesta) {
        Trip viaggio = this.tripService.modificaTitolo(id, richiesta.titolo());

        return creaRisposta(viaggio);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaViaggio(@PathVariable Long id) {
        this.tripService.eliminaViaggio(id);

    }

    @PatchMapping("/{id}/descrizione")
    public TripResponse modificaDescrizione(
            @PathVariable Long id,
            @Valid @RequestBody TripDescrizioneRequest richiesta) {
        Trip viaggio = tripService.modificaDescrizione(
                id,
                richiesta.descrizione()
        );

        return creaRisposta(viaggio);
    }

    @DeleteMapping("/{id}/descrizione")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void rimuoviDescrizione(@PathVariable Long id) {
        this.tripService.rimuoviDescrizione(id);
    }

    @PatchMapping("/{id}/date")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void modificaDate(
            @PathVariable Long id,
            @Valid @RequestBody TripDateRequest richiesta) {
        this.tripService.modificaDate(
                id,
                richiesta.dataInizio(),
                richiesta.dataFine()
        );
    }

    private TripResponse creaRisposta(Trip viaggio) {
        return new TripResponse(
                viaggio.getId(),
                viaggio.getTitolo(),
                viaggio.getDescrizione(),
                viaggio.getDataInizio(),
                viaggio.getDataFine()
        );
    }

}
