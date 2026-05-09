package org.example;

public class MoodAnalysisException extends Exception {

    // ENUM

    enum ExceptionType {

        NULL_MOOD,
        EMPTY_MOOD
    }

    ExceptionType type;

    // CONSTRUCTOR

    public MoodAnalysisException(
            ExceptionType type,
            String message) {

        super(message);

        this.type = type;
    }
}