package com.travelplanner.repository;

import com.travelplanner.entity.Accommodation;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;


public interface AccommodationRepository
        extends JpaRepository<Accommodation, Long> {

    List<Accommodation> findByTrip_Id(Long tripId);
    Optional<Accommodation> findByIdAndTrip_Id(Long id, Long tripId);
}