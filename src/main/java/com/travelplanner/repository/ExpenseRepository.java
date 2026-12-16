package com.travelplanner.repository;

import com.travelplanner.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByTrip_IdOrderByDataAscIdAsc(Long tripId);

    Optional<Expense> findByIdAndTrip_Id(Long id, Long tripId);

    boolean existsByTrip_Id(Long tripId);

    @Query("""
        SELECT SUM(e.importo)
        FROM Expense e
        WHERE e.trip.id = :tripId
        """)
    BigDecimal calcolaTotale(@Param("tripId") Long tripId);
}