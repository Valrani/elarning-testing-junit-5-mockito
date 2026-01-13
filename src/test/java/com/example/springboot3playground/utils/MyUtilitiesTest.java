package com.example.springboot3playground.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.MockedStatic;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class MyUtilitiesTest {

    @Test
    @DisplayName("By rolling 100 dice, we should expect to have every possible value")
    void rollDice_100_times_shouldBeCalled100AndRangeShouldBeCorrect_noMocking() {
        Set<Integer> rolls = new HashSet<>();
        for(int i = 0; i < 100; i++) {
            int result = MyUtilities.rollDice();
            rolls.add(result);
        }

        assertTrue(rolls.stream().allMatch(roll -> 1 <= roll && roll <= 6));
        assertTrue(rolls.containsAll(Set.of(1, 2, 3, 4, 5, 6)));
    }

    @Test
    @DisplayName("This test shows how to mock a static method with Mockito")
    void rollDice_100_times_mockedToAlwaysReturnSix() {
        // create mock in a try-with-resources
        try(MockedStatic mock = mockStatic(MyUtilities.class)) {
            mock.when(() -> MyUtilities.rollDice()).thenReturn(6); // stub

            Set<Integer> rolls = new HashSet<>();
            for(int i = 0; i < 100; i++) {
                int result = MyUtilities.rollDice();
                rolls.add(result);
            }

            mock.verify(() -> MyUtilities.rollDice(), times(100)); // spy
            assertTrue(() -> rolls.stream().allMatch(roll -> roll == 6));
        }
    }

}