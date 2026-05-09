package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class MoodAnalyserTest {

    // TC 1.1

    @Test
    public void givenSadMood_ShouldReturnSad()
            throws MoodAnalysisException {

        MoodAnalyser moodAnalyser =
                new MoodAnalyser(
                        "I am in Sad Mood"
                );

        String mood =
                moodAnalyser.analyseMood();

        assertEquals("SAD", mood);
    }

    // TC 1.2

    @Test
    public void givenHappyMood_ShouldReturnHappy()
            throws MoodAnalysisException {

        MoodAnalyser moodAnalyser =
                new MoodAnalyser(
                        "I am in Happy Mood"
                );

        String mood =
                moodAnalyser.analyseMood();

        assertEquals("HAPPY", mood);
    }

    // TC 2.1

    @Test
    public void givenNullMood_ShouldThrowException() {

        MoodAnalyser moodAnalyser =
                new MoodAnalyser(null);

        Exception exception =
                assertThrows(

                        MoodAnalysisException.class,

                        () -> moodAnalyser.analyseMood()
                );

        assertEquals(
                "Mood should not be Null",

                exception.getMessage()
        );
    }

    // TC 3.2

    @Test
    public void givenEmptyMood_ShouldThrowException() {

        MoodAnalyser moodAnalyser =
                new MoodAnalyser("");

        Exception exception =
                assertThrows(

                        MoodAnalysisException.class,

                        () -> moodAnalyser.analyseMood()
                );

        assertEquals(
                "Mood should not be Empty",

                exception.getMessage()
        );
    }
}