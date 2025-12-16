package com.Project.College.Bus.Tracking.System.controller;

import com.Project.College.Bus.Tracking.System.dto.LocationUpdateRequest;
import com.Project.College.Bus.Tracking.System.model.BusLocation;
import com.Project.College.Bus.Tracking.System.service.LocationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class LocationController {

    private final LocationService locationService;

    @PostMapping("/location/update")
    public ResponseEntity<BusLocation> updateLocation(@RequestBody LocationUpdateRequest request) {
        return ResponseEntity.ok(locationService.updateLocation(request));
    }

        @GetMapping("/buses/{busId}/location")
    public ResponseEntity<BusLocation> getLatestLocation(@PathVariable Long busId) {
        return ResponseEntity.ok(locationService.getLatestLocation(busId));
    }

    @GetMapping("/buses/{busId}/location/history")
    public ResponseEntity<List<BusLocation>> getLocationHistory(@PathVariable Long busId) {
        return ResponseEntity.ok(locationService.getLocationHistory(busId));
    }
}
