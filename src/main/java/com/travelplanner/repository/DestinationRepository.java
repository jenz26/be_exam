package com.travelplanner.repository;

import com.travelplanner.entity.Destination;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface DestinationRepository
        extends JpaRepository<Destination, Long> {

    List<Destination> findByTrip_Id(Long tripId);
    Optional<Destination> findByIdAndTrip_Id(Long id, Long tripId);
    boolean existsByTrip_Id(Long tripId);
}
