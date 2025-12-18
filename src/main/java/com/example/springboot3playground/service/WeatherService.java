package com.example.springboot3playground.service;

import com.example.springboot3playground.service.api.WeatherApi;

public class WeatherService {

    private WeatherApi api;

    public WeatherService(WeatherApi api) {
        this.api = api;
    }

    public String getWelcomeSentence() {
        int temperature = api.getTemperature();
        if (temperature < 0) return "Hello, it's freezing";
        else if (temperature  < 20) return "Hello, it's okay";
        else return "Hello, it's hot";
    }

}
