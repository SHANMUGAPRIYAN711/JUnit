import org.junit.jupiter.api.*;

import org.junit.jupiter.params.ParameterizedTest;

import org.junit.jupiter.params.provider.ValueSource;

public class EmailParameterizedTest {

    UserRegistration user =
            new UserRegistration();


    @ParameterizedTest

    @ValueSource(strings={

            "abc@yahoo.com",

            "abc-100@yahoo.com",

            "abc.100@yahoo.com",

            "abc111@abc.com"
    })

    public void emailValidation(
            String email)

            throws Exception {

        Assertions.assertTrue(

                user.validateEmail(
                        email));
    }

}