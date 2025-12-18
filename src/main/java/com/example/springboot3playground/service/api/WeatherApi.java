package com.example.springboot3playground.service.api;

import com.example.springboot3playground.service.WeatherApiException;

import java.util.Random;

public class WeatherApi {

    public int getTemperature() throws WeatherApiException {
        // some api calls...
        int min = -15;
        int max = 30;
        int temperature = new Random().nextInt((max - min) + 1) + min;
        System.out.println(temperature);
        if (temperature % 2 == 0) return temperature;
        else throw new WeatherApiException();
    }
}
