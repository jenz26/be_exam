package com.travelplanner.service;

import com.travelplanner.entity.Accommodation;
import com.travelplanner.entity.Trip;
import com.travelplanner.repository.AccommodationRepository;
import org.springframework.stereotype.Service;
import com.travelplanner.exception.AlloggioNonTrovatoException;

import java.time.LocalDate;
import java.util.List;

@Service
public class AccommodationService {

    private final AccommodationRepository accommodationRepository;
    private final TripService tripService;

    public AccommodationService(
            AccommodationRepository accommodationRepository,
            TripService tripService) {
        this.accommodationRepository = accommodationRepository;
        this.tripService = tripService;
    }

    public Accommodation creaAlloggio(
            Long tripId,
            String nome,
            String struttura,
            LocalDate checkIn,
            LocalDate checkOut) {

        Trip viaggio = this.tripService.trovaViaggioPerModifica(tripId);

        Accommodation alloggio = new Accommodation(
                nome,
                viaggio,
                struttura,
                checkIn,
                checkOut
        );

        return this.accommodationRepository.save(alloggio);
    }

    public List<Accommodation> trovaAlloggi(Long tripId) {
        this.tripService.trovaViaggio(tripId);
        return this.accommodationRepository.findByTrip_Id(tripId);
    }

    public void eliminaAlloggio(Long tripId, Long accommodationId) {
        this.tripService.trovaViaggioPerModifica(tripId);

        Accommodation alloggio = this.accommodationRepository
                .findByIdAndTrip_Id(accommodationId, tripId)
                .orElseThrow(() ->
                        new AlloggioNonTrovatoException(accommodationId, tripId)
                );

        this.accommodationRepository.delete(alloggio);
    }
}