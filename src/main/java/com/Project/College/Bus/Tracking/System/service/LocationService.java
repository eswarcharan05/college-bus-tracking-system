package com.Project.College.Bus.Tracking.System.service;

import com.Project.College.Bus.Tracking.System.dto.LocationUpdateRequest;
import com.Project.College.Bus.Tracking.System.model.Bus;
import com.Project.College.Bus.Tracking.System.model.BusLocation;
import com.Project.College.Bus.Tracking.System.repository.BusLocationRepository;
import com.Project.College.Bus.Tracking.System.repository.BusRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LocationService {

    private final BusLocationRepository busLocationRepository;
    private final BusRepository busRepository;

    public BusLocation updateLocation(LocationUpdateRequest request) {
        Bus bus = busRepository.findById(request.getBusId())
                .orElseThrow(() -> new RuntimeException("Bus not found"));

        BusLocation location = BusLocation.builder()
                .bus(bus)
                .latitude(request.getLatitude())
                .longitude(request.getLongitude())
                .timestamp(request.getTimestamp() != null ? request.getTimestamp() : LocalDateTime.now())
                .build();

        return busLocationRepository.save(location);
    }

    public BusLocation getLatestLocation(Long busId) {
        return busLocationRepository.findFirstByBusIdOrderByTimestampDesc(busId)
                .orElseThrow(() -> new RuntimeException("Location not found for bus " + busId));
    }

    public List<BusLocation> getLocationHistory(Long busId) {
        return busLocationRepository.findByBusIdOrderByTimestampDesc(busId);
    }
}
