package com.travelplanner.repository;

import com.travelplanner.entity.Excursion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ExcursionRepository
        extends JpaRepository<Excursion, Long> {

    List<Excursion> findByTrip_Id(Long tripId);

    Optional<Excursion> findByIdAndTrip_Id(Long id, Long tripId);
}