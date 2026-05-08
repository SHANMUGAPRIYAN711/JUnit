package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MoodAnalyserTest {

    @Test
    public void givenSadMessage_ShouldReturnSad() {

        MoodAnalyser moodAnalyser =
                new MoodAnalyser();

        String mood =
                moodAnalyser.analyseMood(
                        "I am in Sad Mood"
                );

        assertEquals("SAD", mood);
    }

    @Test
    public void givenHappyMessage_ShouldReturnHappy() {

        MoodAnalyser moodAnalyser =
                new MoodAnalyser();

        String mood =
                moodAnalyser.analyseMood(
                        "I am in Happy Mood"
                );

        assertEquals("HAPPY", mood);
    }
}