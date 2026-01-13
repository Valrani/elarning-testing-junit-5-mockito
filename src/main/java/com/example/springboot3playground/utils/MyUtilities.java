package com.example.springboot3playground.utils;

import java.util.Random;

public class MyUtilities {

    private MyUtilities() {}

    public static int rollDice() {
        return new Random().nextInt(7 - 1) + 1;
    }
}