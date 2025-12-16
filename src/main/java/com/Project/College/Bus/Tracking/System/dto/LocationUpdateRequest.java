package com.Project.College.Bus.Tracking.System.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LocationUpdateRequest {
    private Long busId;
    private Double latitude;
    private Double longitude;
    private LocalDateTime timestamp;
}
