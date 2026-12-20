package com.buddy.notification_time.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;

import com.buddy.notification_time.dto.Location;
import com.buddy.notification_time.dto.UserSession;

@Service
public class LocationService {

    private final Map<Long, Location> locationMap =
            new ConcurrentHashMap<>();

    private final AtomicLong counter = new AtomicLong(100);

    public UserSession generateUserId(String userName) {

        Long userId = counter.incrementAndGet();

        return new UserSession(userId, userName);
    }

    public void updateLocation(Location location) {

        locationMap.put(location.userId(), location);
    }

    public Map<Long, Location> getAllLocations() {

        return Map.copyOf(locationMap);
    }

    public void removeUser(Long userId) {

        locationMap.remove(userId);
    }
    public void deleteUser(Long userId,String userName){
        if(locationMap.containsKey(userId) && userName.equals("lohith")){//only admin can delete the user
            locationMap.remove(userId);
        }
    }
}