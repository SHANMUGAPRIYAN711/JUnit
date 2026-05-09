package org.example;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

public class UserRegistrationParameterizedTest {

    UserRegistration user =
            new UserRegistration();

    @ParameterizedTest
    @CsvSource({

            // VALID EMAILS

            "abc@yahoo.com, true",
            "abc-100@yahoo.com, true",
            "abc.100@yahoo.com, true",
            "abc111@abc.com, true",
            "abc-100@abc.net, true",
            "abc.100@abc.com.au, true",
            "abc@1.com, true",
            "abc@gmail.com.com, true",
            "abc+100@gmail.com, true",

            // INVALID EMAILS

            "abc@.com, false",
            "abc123@gmail.a, false",
            "abc123@.com, false",
            "abc123@.com.com, false",
            ".abc@abc.com, false",
            "abc()*@gmail.com, false",
            "abc@%*.com, false",
            "abc..2002@gmail.com, false",
            "abc.@gmail.com, false",
            "abc@abc@gmail.com, false"
    })

    public void givenEmails_ShouldValidateCorrectly(
            String email,
            boolean expectedResult) {

        try {

            boolean result =
                    user.validateEmail(email);

            assertEquals(expectedResult, result);

        } catch (UserRegistrationException e) {

            assertFalse(expectedResult);
        }
    }
}