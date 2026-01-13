package com.example.springboot3playground.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

class UserServiceTest {

    @BeforeEach
    void setUp() {
    }

    @Test
    @DisplayName("Checking method with an argument captor and an answer")
    void register_loginShouldBeCorrectAndRepositoryMustBeCalled() {
        ArgumentCaptor<String> capturedLogin = ArgumentCaptor.forClass(String.class);
        UserRepository repository = mock(UserRepository.class);
        UserService service = new UserService(repository);
//        when(repository.createUser("aderoose")).thenReturn(new User("aderoose")); // static way
        when(repository.createUser(anyString())).thenAnswer(inv
                -> new User(inv.getArgument(0, String.class))); // dynamic way

        User result = service.register("Robin", "Des bois");

        verify(repository).createUser(capturedLogin.capture());
        assertEquals("rdesbois", capturedLogin.getValue());
        assertEquals(capturedLogin.getValue(), result.getLogin());
    }


    @Test
    @DisplayName("Same but without an argument captor (simpler)")
    void register_shouldCallRepositoryWithCorrectLogin() {
        UserRepository repository = mock(UserRepository.class);
        UserService service = new UserService(repository);

        when(repository.createUser("rdesbois")).thenReturn(new User("rdesbois"));

        User result = service.register("Robin", "Des bois");

        verify(repository).createUser("rdesbois");
        assertEquals("rdesbois", result.getLogin());
    }

}