package com.example.springboot3playground.service;

import com.example.springboot3playground.service.api.WeatherApi;

public class WeatherService {

    private WeatherApi api;

    public WeatherService(WeatherApi api) {
        this.api = api;
    }

    public String getWelcomeSentence() {
        int temperature = api.getTemperature();
        if (temperature < 0) return "It's freezing outside";
        else if (temperature  < 20) return "It's fine outside";
        else return "It's hot outside";
    }

}
