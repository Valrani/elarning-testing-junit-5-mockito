package com.example.springboot3playground.service;

import com.example.springboot3playground.service.api.WeatherApi;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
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
    void getWelcomeSentence_temperatureLessThan0ShouldReturnFreezing() throws WeatherApiException {
        var mockApi = mock(WeatherApi.class);
        var service = new WeatherService(mockApi);
        when(mockApi.getTemperature()).thenReturn(-5);

        String result = service.getWelcomeSentence();

        assertEquals("It's freezing outside", result);
    }

    @Nested
    class GetWelcomeSentenceTest {

        private WeatherApi mockApi;
        private WeatherService service;

        @BeforeEach
        void setUp() {
            this.mockApi = mock(WeatherApi.class);
            this.service = new WeatherService(mockApi);
        }

        @Test
        @DisplayName("Mocking the dependency and spying on the mock - freezing temperature")
        void getWelcomeSentence_temperatureLessThan0ShouldReturnFreezingAndApiShouldHaveBeenCalled() throws WeatherApiException {
            when(mockApi.getTemperature()).thenReturn(-5);

            String result = service.getWelcomeSentence();

            assertEquals("It's freezing outside", result);
            verify(mockApi, times(1)).getTemperature(); // on vérifie que la méthode appelle bien l'API !
            verifyNoMoreInteractions(mockApi);
        }

        @Test
        @DisplayName("Mocking the dependency and spying on the mock - normal temperature")
        void getWelcomeSentence_temperatureLessThan10ShouldReturnNormalAndApiShouldHaveBeenCalled() throws WeatherApiException {
            when(mockApi.getTemperature()).thenReturn(19);

            String result = service.getWelcomeSentence();

            assertEquals("It's fine outside", result);
            verify(mockApi, times(1)).getTemperature(); // on vérifie que la méthode appelle bien l'API !
            verifyNoMoreInteractions(mockApi);
        }

        @Test
        @DisplayName("Mocking the dependency and spying on the mock - hot temperature")
        void getWelcomeSentence_temperatureLessThan10ShouldReturnHotlAndApiShouldHaveBeenCalled() throws WeatherApiException {
            when(mockApi.getTemperature()).thenReturn(20);

            String result = service.getWelcomeSentence();

            assertEquals("It's hot outside", result);
            verify(mockApi, times(1)).getTemperature(); // on vérifie que la méthode appelle bien l'API !
            verifyNoMoreInteractions(mockApi);
        }

        @Test
        @DisplayName("Mocking the dependency and spying on the mock - problem with the API")
        void getWelcomeSentence_problemWithApiShouldReturnErrorMessage() throws WeatherApiException {
            when(mockApi.getTemperature()).thenThrow(new WeatherApiException());

            String result = service.getWelcomeSentence();

            assertEquals("No advice available due to a problem", result);
        }

    }

}