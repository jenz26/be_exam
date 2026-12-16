package com.travelplanner.service;

import com.travelplanner.entity.Transport;
import com.travelplanner.entity.Trip;
import com.travelplanner.repository.TransportRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import com.travelplanner.exception.TrasportoNonTrovatoException;

@Service
public class TransportService {

    private final TransportRepository transportRepository;
    private final TripService tripService;

    public TransportService(
            TransportRepository transportRepository,
            TripService tripService) {
        this.transportRepository = transportRepository;
        this.tripService = tripService;
    }

    public Transport creaTrasporto(Long tripId, String nome, String mezzo) {
        Trip viaggio = this.tripService.trovaViaggioPerModifica(tripId);

        Transport trasporto = new Transport(nome, viaggio, mezzo);

        return this.transportRepository.save(trasporto);
    }

    public List<Transport> trovaTrasporti(Long tripId) {
        this.tripService.trovaViaggio(tripId);
        return this.transportRepository.findByTrip_Id(tripId);
    }

    public void eliminaTrasporto(Long tripId, Long transportId) {
        this.tripService.trovaViaggioPerModifica(tripId);

        Transport trasporto = this.transportRepository
                .findByIdAndTrip_Id(transportId, tripId)
                .orElseThrow(() ->
                        new TrasportoNonTrovatoException(transportId, tripId)
                );

        this.transportRepository.delete(trasporto);
    }
}