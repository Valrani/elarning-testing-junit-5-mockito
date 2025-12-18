package com.example.springboot3playground.service;

import com.example.springboot3playground.service.api.WeatherApi;

public class WeatherService {

    private WeatherApi api;

    public WeatherService(WeatherApi api) {
        this.api = api;
    }

    public String getWelcomeSentence() {
        try {
            int temperature = api.getTemperature();
            if (temperature < 0) return "It's freezing outside";
            else if (temperature < 20) return "It's fine outside";
            else return "It's hot outside";
        } catch (WeatherApiException e) {
            return "No advice available due to a problem";
        }
    }

}
