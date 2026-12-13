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
