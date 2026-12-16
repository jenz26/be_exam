package com.travelplanner.service;

import com.travelplanner.entity.Destination;
import com.travelplanner.entity.Trip;
import com.travelplanner.repository.DestinationRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import com.travelplanner.exception.DestinazioneNonTrovataException;

@Service
public class DestinationService {

    private final DestinationRepository destinationRepository;
    private final TripService tripService;

    public DestinationService(
            DestinationRepository destinationRepository,
            TripService tripService) {
        this.destinationRepository = destinationRepository;
        this.tripService = tripService;
    }

    public Destination creaDestinazione(
            Long tripId, String citta, String paese) {

        Trip viaggio = this.tripService.trovaViaggioPerModifica(tripId);

        Destination destinazione = new Destination(citta, paese, viaggio);

        return this.destinationRepository.save(destinazione);
    }

    public List<Destination> trovaDestinazioni(Long tripId) {
        this.tripService.trovaViaggio(tripId);
        return this.destinationRepository.findByTrip_Id(tripId);
    }

    public Destination trovaDestinazione(Long tripId, Long destinationId) {
        this.tripService.trovaViaggio(tripId);
        return caricaDestinazione(tripId, destinationId);
    }

    private Destination caricaDestinazione(Long tripId, Long destinationId) {
        return this.destinationRepository.findByIdAndTrip_Id(destinationId, tripId)
                .orElseThrow(() -> new DestinazioneNonTrovataException(destinationId, tripId));
    }

    public void eliminaDestinazione(Long tripId, Long destinationId) {
        this.tripService.trovaViaggioPerModifica(tripId);

        Destination destinazione = caricaDestinazione(tripId, destinationId);

        this.destinationRepository.delete(destinazione);
    }

    public Destination modificaDestinazione(
            Long tripId, Long destinationId, String citta, String paese) {

        this.tripService.trovaViaggioPerModifica(tripId);

        Destination destinazione = caricaDestinazione(tripId, destinationId);

        destinazione.modificaDati(citta, paese);

        return this.destinationRepository.save(destinazione);
    }
}
