package com.example.springboot3playground.service.api;

import java.util.Random;

public class WeatherApi {

    public int getTemperature() {
        // some api calls...
        int min = -15;
        int max = 30;
        return new Random().nextInt((max - min) + 1) + min;
    }
}
