package com.example.alpha_projectgamedealer.models;

public class ApiData {

    private double temperature;
    private int humidity;
    private double windSpeed;

    public ApiData(double temperature, int humidity, double windSpeed) {
        this.temperature = temperature;
        this.humidity = humidity;
        this.windSpeed = windSpeed;
    }

    public double getTemperature() {
        return temperature;
    }

    public int getHumidity() {
        return humidity;
    }

    public double getWindSpeed() {
        return windSpeed;
    }
}