package com.travelplanner.controller;

import jakarta.validation.Valid;

import com.travelplanner.dto.ExpenseCreateRequest;
import com.travelplanner.dto.ExpenseResponse;
import com.travelplanner.dto.ExpenseTotalResponse;
import com.travelplanner.entity.Expense;
import com.travelplanner.service.ExpenseService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/trips/{tripId}/expenses")
public class ExpenseController {

    private final ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse creaSpesa(
            @PathVariable Long tripId,
            @Valid @RequestBody ExpenseCreateRequest richiesta) {

        Expense spesa = this.expenseService.creaSpesa(
                tripId,
                richiesta.descrizione(),
                richiesta.importo(),
                richiesta.data()
        );

        return creaRisposta(spesa);
    }

    @GetMapping
    public List<ExpenseResponse> trovaSpese(
            @PathVariable Long tripId) {

        List<Expense> spese = this.expenseService.trovaSpese(tripId);
        List<ExpenseResponse> risposte = new ArrayList<>();

        for (Expense spesa : spese) {
            risposte.add(creaRisposta(spesa));
        }

        return risposte;
    }

    @GetMapping("/totale")
    public ExpenseTotalResponse calcolaTotale(
            @PathVariable Long tripId) {

        return new ExpenseTotalResponse(
                tripId,
                this.expenseService.calcolaTotale(tripId),
                "EUR"
        );
    }

    @DeleteMapping("/{expenseId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminaSpesa(
            @PathVariable Long tripId,
            @PathVariable Long expenseId) {

        this.expenseService.eliminaSpesa(tripId, expenseId);
    }

    private ExpenseResponse creaRisposta(Expense spesa) {
        return new ExpenseResponse(
                spesa.getId(),
                spesa.getDescrizione(),
                spesa.getImporto(),
                spesa.getData(),
                spesa.getTrip().getId()
        );
    }
}