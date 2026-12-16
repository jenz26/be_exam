package com.travelplanner.service;

import com.travelplanner.entity.Excursion;
import com.travelplanner.entity.Trip;
import com.travelplanner.exception.EscursioneNonTrovataException;
import com.travelplanner.repository.ExcursionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExcursionService {

    private final ExcursionRepository excursionRepository;
    private final TripService tripService;

    public ExcursionService(
            ExcursionRepository excursionRepository,
            TripService tripService) {
        this.excursionRepository = excursionRepository;
        this.tripService = tripService;
    }

    public Excursion creaEscursione(
            Long tripId, String nome, Integer durataMinuti) {

        Trip viaggio = this.tripService.trovaViaggioPerModifica(tripId);

        Excursion escursione = new Excursion(
                nome,
                viaggio,
                durataMinuti
        );

        return this.excursionRepository.save(escursione);
    }

    public List<Excursion> trovaEscursioni(Long tripId) {
        this.tripService.trovaViaggio(tripId);
        return this.excursionRepository.findByTrip_Id(tripId);
    }

    public void eliminaEscursione(Long tripId, Long excursionId) {
        this.tripService.trovaViaggioPerModifica(tripId);

        Excursion escursione = this.excursionRepository
                .findByIdAndTrip_Id(excursionId, tripId)
                .orElseThrow(() ->
                        new EscursioneNonTrovataException(excursionId, tripId)
                );

        this.excursionRepository.delete(escursione);
    }
}