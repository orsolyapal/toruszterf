package com.example;

public class ToruszDto {
    private String radius;
    private String distance;

    public ToruszDto(String radius, String distance) {
        this.radius = radius;
        this.distance = distance;
    }

    public String getRadius() {
        return radius;
    }

    public String getDistance() {
        return distance;
    }
}
