package com.travelplanner.controller;

import jakarta.validation.Valid;

import com.travelplanner.dto.TransportCreateRequest;
import com.travelplanner.dto.TransportResponse;
import com.travelplanner.entity.Transport;
import com.travelplanner.service.TransportService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.ArrayList;

@RestController
@RequestMapping("/api/trips/{tripId}/transports")
public class TransportController {

    private final TransportService transportService;

    public TransportController(TransportService transportService) {
        this.transportService = transportService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TransportResponse creaTrasporto(
            @PathVariable Long tripId,
            @Valid @RequestBody TransportCreateRequest richiesta) {

        Transport trasporto = this.transportService.creaTrasporto(
                tripId,
                richiesta.nome(),
                richiesta.mezzo()
        );

        return creaRisposta(trasporto);
    }

    @GetMapping
    public List<TransportResponse> trovaTrasporti(
            @PathVariable Long tripId) {

        List<Transport> trasporti = this.transportService.trovaTrasporti(tripId);
        List<TransportResponse> risposte = new ArrayList<>();

        for (Transport trasporto : trasporti) {
            risposte.add(creaRisposta(trasporto));
        }

        return risposte;
    }

    @DeleteMapping("/{transportId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaTrasporto(
            @PathVariable Long tripId,
            @PathVariable Long transportId) {

        this.transportService.eliminaTrasporto(tripId, transportId);
    }

    private TransportResponse creaRisposta(Transport trasporto) {
        return new TransportResponse(
                trasporto.getId(),
                trasporto.getNome(),
                trasporto.getMezzo(),
                trasporto.getTrip().getId()
        );
    }
}
