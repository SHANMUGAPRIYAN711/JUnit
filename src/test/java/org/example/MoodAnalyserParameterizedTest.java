package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class MoodAnalyserParameterizedTest {

    @ParameterizedTest
    @CsvSource({

            "'I am in Sad Mood', SAD",
            "'I am in Happy Mood', HAPPY",
            "'Sad Day', SAD",
            "'Wonderful Day', HAPPY"
    })

    public void givenMultipleMessages_ShouldReturnMood(
            String message,
            String expectedMood) {

        MoodAnalyser moodAnalyser =
                new MoodAnalyser();

        String result =
                moodAnalyser.analyseMood(message);

        assertEquals(expectedMood, result);
    }
}