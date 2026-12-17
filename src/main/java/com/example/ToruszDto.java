/*
* File: ToruszDto.java
* Author: Pál Orsolya
* Copyright: 2026, Pál Orsolya
* Group: Szoft II-E
* Date: 2026-12-13
* Github: https://github.com/orsolyapal/
* Licenc: MIT
*/

package com.example;

public class ToruszDto {
    private String radius;
    private String distance;

    public ToruszDto(String radius, String distance) {
        this.radius = radius;
        this.distance = distance;
    }

    protected String getRadius() {
        return radius;
    }

    protected String getDistance() {
        return distance;
    }
}
