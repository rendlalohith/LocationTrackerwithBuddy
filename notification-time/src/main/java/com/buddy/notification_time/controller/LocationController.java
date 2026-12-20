package com.buddy.notification_time.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.RestClientException;

import com.buddy.notification_time.dto.JoinRequest;
import com.buddy.notification_time.dto.Location;
import com.buddy.notification_time.dto.MessageRequest;
import com.buddy.notification_time.dto.RoutingRequest;
import com.buddy.notification_time.dto.RoutingResponse;
import com.buddy.notification_time.dto.UserSession;
import com.buddy.notification_time.service.LocationService;
import com.buddy.notification_time.service.MessageService;
import com.buddy.notification_time.service.RoutingService;

@Controller
public class LocationController {

    private final LocationService locationService;
    private final MessageService messageService;
    private final RoutingService routingService;

    public LocationController(LocationService locationService,MessageService messageService, RoutingService routingService){
        this.locationService = locationService;
        this.messageService = messageService;
        this.routingService = routingService;
    }

    // User joins the application
    @MessageMapping("/join")
    @SendTo("/lohithTopic/users")
    public UserSession join(JoinRequest request) {

        return locationService.generateUserId(request.userName());
    }

    // User shares their location
    @MessageMapping("/location")
    @SendTo("/lohithTopic/location")
    public Map<Long, Location> addLocation(Location location) {

        System.out.println(
            "Location received from: " + location.userName()
        );

        locationService.updateLocation(location);

        return locationService.getAllLocations();
    }
    @MessageMapping("/location/delete")
    @SendTo("/lohithTopic/location")
    public Map<Long, Location> deleteLocation(Location location) {
        locationService.removeUser(location.userId());
        return locationService.getAllLocations();
    }
    @MessageMapping("/message/sent")//send to the lohithTopic/message/sent
    public void sendMessage(MessageRequest messageRequest){
        messageService.sendMessageToUser(messageRequest);
        return;
    }
    @MessageMapping("/message/broadcast")
    @SendTo("/lohithTopic/messages")
    public String sendMessagetoAll(String message){
        return message;
    }
    public record AdminDeleteRequest(Long targetUserId, String adminName) {}

@MessageMapping("/location/admin/delete")
@SendTo("/lohithTopic/location")
public Map<Long, Location> adminRemoveUser(AdminDeleteRequest req) {
    locationService.deleteUser(req.targetUserId(), req.adminName());
    return locationService.getAllLocations();
}
    @PostMapping("/location/startToend")
    public RoutingResponse getRoutinginfo(@RequestBody RoutingRequest request){
        return routingService.getRouting(request);
    }
}
@RestControllerAdvice
class ApiErrors {
    @ExceptionHandler({IllegalArgumentException.class, RestClientException.class})
    ResponseEntity<String> bad(Exception e) { return ResponseEntity.badRequest().body(e.getMessage()); }
}