package com.buddy.notification_time.dto;

public record Location(
    Long userId,
    String userName,
    double latitude,
    double longitude
) {}