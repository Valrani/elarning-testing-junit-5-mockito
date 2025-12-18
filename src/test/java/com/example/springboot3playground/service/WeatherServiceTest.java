package com.example.springboot3playground.service;

import com.example.springboot3playground.service.api.WeatherApi;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class WeatherServiceTest {

    @Test
    @DisplayName("Not a unit test")
    void getWelcomeSentence_notAUnitTest() {
        // Arrange
        var service = new WeatherService(new WeatherApi());
        // Act
        String result = service.getWelcomeSentence();
        // Assert
        assertEquals("It's freezing outside", result);
    }

    @Test
    @DisplayName("Mocking the dependency")
    void getWelcomeSentence_temperatureLessThan0ShouldReturnFreezing() {
        // Arrange
        var mockApi = mock(WeatherApi.class);
        var service = new WeatherService(mockApi);
        when(mockApi.getTemperature()).thenReturn(-5);
        // Act
        String result = service.getWelcomeSentence();
        // Assert
        assertEquals("It's freezing outside", result);
    }

    @Test
    @DisplayName("Mocking the dependency and spying on the mock")
    void getWelcomeSentence_temperatureLessThan0ShouldReturnFreezingAndApiShouldHaveBeenCalled() {
        // Arrange
        var mockApi = mock(WeatherApi.class);
        var service = new WeatherService(mockApi);
        when(mockApi.getTemperature()).thenReturn(-5);
        // Act
        String result = service.getWelcomeSentence();
        // Assert
        assertEquals("It's freezing outside", result);
        verify(mockApi, times(1)).getTemperature(); // on vérifie que la méthode appelle bien l'API !
    }

    @Test
    @DisplayName("Mocking the dependency and spying on the mock and the SUT")
    void getWelcomeSentence_temperatureLessThan0ShouldReturnFreezingAndApiShouldHaveBeenCalledAndMockToo() {
        // Arrange
        var mockApi = mock(WeatherApi.class);
        var service = spy(new WeatherService(mockApi));
        when(mockApi.getTemperature()).thenReturn(-5);
        // Act
        String result = service.getWelcomeSentence();
        // Assert
        assertEquals("It's freezing outside", result);
        verify(mockApi, times(1)).getTemperature(); // on vérifie que la méthode appelle bien l'API !
        verify(service, times(1)).getWelcomeSentence();
    }
}