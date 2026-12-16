package com.travelplanner.repository;

import com.travelplanner.entity.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ActivityRepository extends JpaRepository<Activity, Long> {

    boolean existsByTrip_Id(Long tripId);
}