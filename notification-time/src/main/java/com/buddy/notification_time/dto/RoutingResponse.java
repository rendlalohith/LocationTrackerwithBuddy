package com.buddy.notification_time.dto;

import java.util.List;

public record RoutingResponse(
        double distanceInMeters,
        double distanceInKm,
        double durationInSeconds,
        List<RoutePoint> coordinates
) {
    public record RoutePoint(
            double latitude,
            double longitude
    ) {}
}

