package com.Project.College.Bus.Tracking.System.repository;

import com.Project.College.Bus.Tracking.System.model.Route;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RouteRepository extends JpaRepository<Route, Long> {
}
