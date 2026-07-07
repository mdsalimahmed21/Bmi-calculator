package com.example.myapplication.utils;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class HealthUtils {
    private static final List<String> HEALTH_TIPS = Arrays.asList(
            "Drink at least 8 glasses of water daily.",
            "Include more fiber in your diet.",
            "Walk for at least 30 minutes every day.",
            "Avoid sugary drinks and snacks.",
            "Get 7-8 hours of sleep each night.",
            "Practice mindful eating.",
            "Keep your posture straight.",
            "Take the stairs instead of the elevator.",
            "Reduce salt and sugar intake.",
            "Eat more fruits and vegetables."
    );

    public static String getRandomTip() {
        return HEALTH_TIPS.get(new Random().nextInt(HEALTH_TIPS.size()));
    }
}
