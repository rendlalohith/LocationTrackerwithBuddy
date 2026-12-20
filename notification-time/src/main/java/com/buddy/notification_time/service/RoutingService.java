package com.buddy.notification_time.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import com.buddy.notification_time.dto.RoutingRequest;
import com.buddy.notification_time.dto.RoutingResponse;

import tools.jackson.databind.JsonNode;

@Service
public class RoutingService {
    @Autowired
    private RestClient restClient;
    public RoutingResponse getRouting(RoutingRequest request){
        validateCoordinates(request);
        String baseUrl = "https://router.project-osrm.org";
        String url = baseUrl
                + "/route/v1/driving/"
                + request.latitudeStart() + ","
                + request.longitudeStart() + ";"
                + request.latitudeEnd() + ","
                + request.longitudeEnd()
                + "?overview=full&geometries=geojson&steps=false";
//JsonNode root = restClient.get().uri(url).retrieve().body(JsonNode.class);
        JsonNode client = restClient.get()// applying the get method for accessing the data from the url
        .uri(url)//url
        .retrieve()//taking the response from the url
        .body(JsonNode.class);// in the Json formate
        if (client == null || client.path("routes").isEmpty()) {
    throw new IllegalArgumentException("No route found");
}
        double distance = client.get("routes").get(0).get("distance").asDouble();
        double duration = client.get("routes").get(0).get("duration").asDouble();
        double distanceInKm = distance / 1000.0;
        double distanceInMeters = distance;
        double durationInSeconds = duration;
        List<RoutingResponse.RoutePoint> coordinates =
                new ArrayList<>();

        JsonNode points = client.get("routes").get(0).get("geometry").get("coordinates");
        for (JsonNode point : points) {

            double longitude = point.get(0).asDouble();
            double latitude = point.get(1).asDouble();

            coordinates.add(
                    new RoutingResponse.RoutePoint(
                            latitude,
                            longitude
                    )
            );
        }

        return new RoutingResponse(distanceInKm, distanceInMeters, durationInSeconds, coordinates);
    }
    private void validateCoordinates(RoutingRequest request) {

        if (request.latitudeStart() < -90 ||
                request.latitudeStart() > 90 ||
                request.latitudeEnd() < -90 ||
                request.latitudeEnd() > 90) {
            throw new IllegalArgumentException(
                    "Invalid latitude"
            );
        }

        if (request.longitudeStart() < -180 ||
                request.longitudeStart() > 180 ||
                request.longitudeEnd() < -180 ||
                request.longitudeEnd() > 180) {
            throw new IllegalArgumentException(
                    "Invalid longitude"
            );
        }
    }
}
