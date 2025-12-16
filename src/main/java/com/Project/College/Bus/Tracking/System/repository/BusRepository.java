package com.Project.College.Bus.Tracking.System.repository;

import com.Project.College.Bus.Tracking.System.model.Bus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BusRepository extends JpaRepository<Bus, Long> {
    List<Bus> findByRouteId(Long routeId);
}
