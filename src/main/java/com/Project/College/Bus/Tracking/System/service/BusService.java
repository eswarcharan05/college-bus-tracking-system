package com.Project.College.Bus.Tracking.System.service;

import com.Project.College.Bus.Tracking.System.model.Bus;
import com.Project.College.Bus.Tracking.System.model.Route;
import com.Project.College.Bus.Tracking.System.repository.BusRepository;
import com.Project.College.Bus.Tracking.System.repository.RouteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BusService {

    private final BusRepository busRepository;
    private final RouteRepository routeRepository;

    public Bus registerBus(Bus bus) {
        return busRepository.save(bus);
    }

    public List<Bus> getAllBuses() {
        return busRepository.findAll();
    }

    public List<Bus> getBusesByRoute(Long routeId) {
        return busRepository.findByRouteId(routeId);
    }

    public Route createRoute(Route route) {
        return routeRepository.save(route);
    }

    public List<Route> getAllRoutes() {
        return routeRepository.findAll();
    }
}
