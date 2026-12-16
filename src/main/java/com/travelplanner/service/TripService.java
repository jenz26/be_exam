package com.travelplanner.service;

import com.travelplanner.entity.Trip;
import com.travelplanner.entity.User;
import com.travelplanner.entity.Role;
import com.travelplanner.security.UtenteCorrenteService;
import org.springframework.security.access.AccessDeniedException;
import com.travelplanner.repository.TripRepository;
import org.springframework.stereotype.Service;
import com.travelplanner.exception.ViaggioNonTrovatoException;
import com.travelplanner.repository.DestinationRepository;
import com.travelplanner.exception.ViaggioConDestinazioniException;
import com.travelplanner.repository.ActivityRepository;
import com.travelplanner.exception.ViaggioConAttivitaException;
import com.travelplanner.repository.ExpenseRepository;
import com.travelplanner.exception.ViaggioConSpeseException;

import java.time.LocalDate;
import java.util.List;

@Service
public class TripService {

    private final TripRepository tripRepository;
    private final DestinationRepository destinationRepository;
    private final ActivityRepository activityRepository;
    private final ExpenseRepository expenseRepository;
    private final UtenteCorrenteService utenteCorrenteService;

    public TripService(
            TripRepository tripRepository,
            DestinationRepository destinationRepository,
            ActivityRepository activityRepository,
            ExpenseRepository expenseRepository,
            UtenteCorrenteService utenteCorrenteService) {

        this.tripRepository = tripRepository;
        this.destinationRepository = destinationRepository;
        this.activityRepository = activityRepository;
        this.expenseRepository = expenseRepository;
        this.utenteCorrenteService = utenteCorrenteService;
    }

    public Trip creaViaggio(String titolo, String descrizione) {
        User proprietario = this.utenteCorrenteService.recuperaUtente();
        Trip viaggio = new Trip(titolo, proprietario);

        if (descrizione != null) {
            viaggio.setDescrizione(descrizione);
        }

        return this.tripRepository.save(viaggio);
    }

    public Trip trovaViaggio(Long id) {
        User utente = this.utenteCorrenteService.recuperaUtente();
        Trip viaggio = caricaViaggio(id);

        if (utente.getRuolo() == Role.ADMIN
                || utente.getRuolo() == Role.TRAVEL_AGENT
                || appartieneA(viaggio, utente)) {
            return viaggio;
        }
        throw new AccessDeniedException("Non hai il permesso di consultare questo viaggio.");
    }

    public Trip trovaViaggioPerModifica(Long id) {
        User utente = this.utenteCorrenteService.recuperaUtente();
        Trip viaggio = caricaViaggio(id);

        if (utente.getRuolo() == Role.ADMIN || appartieneA(viaggio, utente)) {
            return viaggio;
        }
        throw new AccessDeniedException("Non hai il permesso di modificare questo viaggio.");
    }

    public List<Trip> trovaTuttiViaggi() {
        User utente = this.utenteCorrenteService.recuperaUtente();
        if (utente.getRuolo() == Role.ADMIN || utente.getRuolo() == Role.TRAVEL_AGENT) {
            return this.tripRepository.findAll();
        }
        return this.tripRepository.findByProprietario_Id(utente.getId());
    }

    private Trip caricaViaggio(Long id) {
        return this.tripRepository.findById(id)
                .orElseThrow(() -> new ViaggioNonTrovatoException(id));
    }

    private boolean appartieneA(Trip viaggio, User utente) {
        return viaggio.getProprietario() != null
                && viaggio.getProprietario().getId().equals(utente.getId());
    }

    public Trip modificaTitolo(Long id, String nuovoTitolo) {
        Trip viaggio = this.trovaViaggioPerModifica(id);
        viaggio.setTitolo(nuovoTitolo);
        return this.tripRepository.save(viaggio);
    }

    public void eliminaViaggio(Long id) {
        Trip viaggio = this.trovaViaggioPerModifica(id);

        if (this.destinationRepository.existsByTrip_Id(id)) {
            throw new ViaggioConDestinazioniException();
        }

        if (this.activityRepository.existsByTrip_Id(id)) {
            throw new ViaggioConAttivitaException();
        }

        if (this.expenseRepository.existsByTrip_Id(id)) {
            throw new ViaggioConSpeseException();
        }

        this.tripRepository.delete(viaggio);
    }

    public Trip modificaDescrizione(Long id, String descrizione) {
        Trip viaggio = this.trovaViaggioPerModifica(id);
        viaggio.setDescrizione(descrizione);
        return this.tripRepository.save(viaggio);
    }

    public void rimuoviDescrizione(Long id) {
        Trip viaggio = this.trovaViaggioPerModifica(id);
        viaggio.rimuoviDescrizione();
        this.tripRepository.save(viaggio);
    }

    public void modificaDate(Long id, LocalDate dataInizio, LocalDate dataFine) {
        Trip viaggio = this.trovaViaggioPerModifica(id);
        viaggio.modificaDate(dataInizio, dataFine);
        this.tripRepository.save(viaggio);
    }

}
