package com.travelplanner.service;

import com.travelplanner.entity.Expense;
import com.travelplanner.entity.Trip;
import com.travelplanner.exception.SpesaNonTrovataException;
import com.travelplanner.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {

    private final ExpenseRepository expenseRepository;
    private final TripService tripService;

    public ExpenseService(
            ExpenseRepository expenseRepository,
            TripService tripService) {
        this.expenseRepository = expenseRepository;
        this.tripService = tripService;
    }

    public Expense creaSpesa(
            Long tripId,
            String descrizione,
            BigDecimal importo,
            LocalDate data) {

        Trip viaggio = this.tripService.trovaViaggioPerModifica(tripId);

        Expense spesa = new Expense(
                descrizione,
                importo,
                data,
                viaggio
        );

        return this.expenseRepository.save(spesa);
    }

    public List<Expense> trovaSpese(Long tripId) {
        this.tripService.trovaViaggio(tripId);
        return this.expenseRepository.findByTrip_IdOrderByDataAscIdAsc(tripId);
    }

    public BigDecimal calcolaTotale(Long tripId) {
        this.tripService.trovaViaggio(tripId);

        BigDecimal totale = this.expenseRepository.calcolaTotale(tripId);

        if (totale == null) {
            return BigDecimal.ZERO;
        }

        return totale;
    }

    public void eliminaSpesa(Long tripId, Long expenseId) {
        this.tripService.trovaViaggioPerModifica(tripId);

        Expense spesa = this.expenseRepository
                .findByIdAndTrip_Id(expenseId, tripId)
                .orElseThrow(() ->
                        new SpesaNonTrovataException(expenseId, tripId)
                );

        this.expenseRepository.delete(spesa);
    }
}