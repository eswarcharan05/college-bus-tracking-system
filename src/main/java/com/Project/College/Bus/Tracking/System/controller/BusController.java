package com.Project.College.Bus.Tracking.System.controller;

import com.Project.College.Bus.Tracking.System.model.Bus;
import com.Project.College.Bus.Tracking.System.model.Route;
import com.Project.College.Bus.Tracking.System.service.BusService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class BusController {

    private final BusService busService;

    @PostMapping("/buses")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Bus> registerBus(@RequestBody Bus bus) {
        return ResponseEntity.ok(busService.registerBus(bus));
    }

    @GetMapping("/buses")
    public ResponseEntity<List<Bus>> getAllBuses() {
        return ResponseEntity.ok(busService.getAllBuses());
    }

    @PostMapping("/routes")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Route> createRoute(@RequestBody Route route) {
        return ResponseEntity.ok(busService.createRoute(route));
    }

    @GetMapping("/routes")
    public ResponseEntity<List<Route>> getAllRoutes() {
        return ResponseEntity.ok(busService.getAllRoutes());
    }

    @GetMapping("/routes/{routeId}/buses")
    public ResponseEntity<List<Bus>> getBusesByRoute(@PathVariable Long routeId) {
        return ResponseEntity.ok(busService.getBusesByRoute(routeId));
    }
}
