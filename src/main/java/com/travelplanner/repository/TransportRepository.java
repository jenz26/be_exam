package com.travelplanner.repository;

import com.travelplanner.entity.Transport;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TransportRepository extends JpaRepository<Transport, Long> {

    List<Transport> findByTrip_Id(Long tripId);
    Optional<Transport> findByIdAndTrip_Id(Long id, Long tripId);
}