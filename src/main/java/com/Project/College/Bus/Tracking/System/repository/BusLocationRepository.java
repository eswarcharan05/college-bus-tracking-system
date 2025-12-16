package com.Project.College.Bus.Tracking.System.repository;

import com.Project.College.Bus.Tracking.System.model.BusLocation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface BusLocationRepository extends JpaRepository<BusLocation, Long> {

    // Find latest location for a bus
    Optional<BusLocation> findFirstByBusIdOrderByTimestampDesc(Long busId);

    // Find location history for a bus
    List<BusLocation> findByBusIdOrderByTimestampDesc(Long busId);
}
