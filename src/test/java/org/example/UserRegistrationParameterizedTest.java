package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class UserRegistrationParameterizedTest {

    UserRegistration user =
            new UserRegistration();

    @ParameterizedTest
    @CsvSource({

            "abc@yahoo.com, true",
            "abc-100@yahoo.com, true",
            "abc@.com, false",
            "abc123@gmail.a, false"
    })

    public void givenEmails_ShouldValidateCorrectly(
            String email,
            boolean expectedResult) {

        boolean result =
                user.validateEmail(email);

        assertEquals(expectedResult, result);
    }
}