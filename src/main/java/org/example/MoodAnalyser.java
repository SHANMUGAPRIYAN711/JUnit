package org.example;

public class MoodAnalyser {

    private String message;

    // DEFAULT CONSTRUCTOR

    public MoodAnalyser() {
    }

    // PARAMETERIZED CONSTRUCTOR

    public MoodAnalyser(String message) {

        this.message = message;
    }

    // ANALYSE MOOD METHOD

    public String analyseMood()
            throws MoodAnalysisException {

        try {

            // EMPTY MOOD

            if (message.length() == 0) {

                throw new MoodAnalysisException(

                        MoodAnalysisException
                                .ExceptionType.EMPTY_MOOD,

                        "Mood should not be Empty"
                );
            }

            // SAD MOOD

            if (message.contains("Sad")) {

                return "SAD";
            }

            // HAPPY MOOD

            return "HAPPY";

        } catch (NullPointerException e) {

            // NULL MOOD

            throw new MoodAnalysisException(

                    MoodAnalysisException
                            .ExceptionType.NULL_MOOD,

                    "Mood should not be Null"
            );
        }
    }
}