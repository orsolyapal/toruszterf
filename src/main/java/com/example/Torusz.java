/*
* File: Torusz.java
* Author: Pál Orsolya
* Copyright: 2026, Pál Orsolya
* Group: Szoft II-E
* Date: 2026-12-13
* Github: https://github.com/orsolyapal/
* Licenc: MIT
*/

package com.example;

public class Torusz {
    private double radius;
    private double distance;

    public Torusz(double radius, double distance){
        this.radius = radius;
        this.distance = distance;
    }

    public double countVolume(){
        return 2*Math.pow(Math.PI,2)*distance*Math.pow(radius,2);
    }
}
