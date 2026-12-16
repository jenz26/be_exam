package com.travelplanner.controller;

import jakarta.validation.Valid;

import com.travelplanner.dto.ExcursionCreateRequest;
import com.travelplanner.dto.ExcursionResponse;
import com.travelplanner.entity.Excursion;
import com.travelplanner.service.ExcursionService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/trips/{tripId}/excursions")
public class ExcursionController {

    private final ExcursionService excursionService;

    public ExcursionController(ExcursionService excursionService) {
        this.excursionService = excursionService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExcursionResponse creaEscursione(
            @PathVariable Long tripId,
            @Valid @RequestBody ExcursionCreateRequest richiesta) {

        Excursion escursione = this.excursionService.creaEscursione(
                tripId,
                richiesta.nome(),
                richiesta.durataMinuti()
        );

        return creaRisposta(escursione);
    }

    @GetMapping
    public List<ExcursionResponse> trovaEscursioni(
            @PathVariable Long tripId) {

        List<Excursion> escursioni =
                this.excursionService.trovaEscursioni(tripId);

        List<ExcursionResponse> risposte = new ArrayList<>();

        for (Excursion escursione : escursioni) {
            risposte.add(creaRisposta(escursione));
        }

        return risposte;
    }

    @DeleteMapping("/{excursionId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaEscursione(
            @PathVariable Long tripId,
            @PathVariable Long excursionId) {

        this.excursionService.eliminaEscursione(tripId, excursionId);
    }

    private ExcursionResponse creaRisposta(Excursion escursione) {
        return new ExcursionResponse(
                escursione.getId(),
                escursione.getNome(),
                escursione.getDurataMinuti(),
                escursione.getTrip().getId()
        );
    }
}