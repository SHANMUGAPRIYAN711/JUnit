package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserRegistrationTest {

    UserRegistration user =
            new UserRegistration();

    // FIRST NAME

    @Test
    public void givenValidFirstName_ShouldReturnTrue()
            throws UserRegistrationException {

        assertTrue(
                user.validateFirstName("Shan")
        );
    }

    @Test
    public void givenInvalidFirstName_ShouldThrowException() {

        Exception exception =
                assertThrows(
                        UserRegistrationException.class,

                        () -> user.validateFirstName("shan")
                );

        assertEquals(
                "Invalid First Name",
                exception.getMessage()
        );
    }

    // LAST NAME

    @Test
    public void givenValidLastName_ShouldReturnTrue()
            throws UserRegistrationException {

        assertTrue(
                user.validateLastName("Kumar")
        );
    }

    @Test
    public void givenInvalidLastName_ShouldThrowException() {

        Exception exception =
                assertThrows(
                        UserRegistrationException.class,

                        () -> user.validateLastName("kumar")
                );

        assertEquals(
                "Invalid Last Name",
                exception.getMessage()
        );
    }

    // EMAIL

    @Test
    public void givenValidEmail_ShouldReturnTrue()
            throws UserRegistrationException {

        assertTrue(
                user.validateEmail("abc@yahoo.com")
        );
    }

    @Test
    public void givenInvalidEmail_ShouldThrowException() {

        Exception exception =
                assertThrows(
                        UserRegistrationException.class,

                        () -> user.validateEmail("abc@.com")
                );

        assertEquals(
                "Invalid Email",
                exception.getMessage()
        );
    }

    // MOBILE

    @Test
    public void givenValidMobile_ShouldReturnTrue()
            throws UserRegistrationException {

        assertTrue(
                user.validateMobile("91 9876543210")
        );
    }

    @Test
    public void givenInvalidMobile_ShouldThrowException() {

        Exception exception =
                assertThrows(
                        UserRegistrationException.class,

                        () -> user.validateMobile("919876543210")
                );

        assertEquals(
                "Invalid Mobile Number",
                exception.getMessage()
        );
    }

    // PASSWORD

    @Test
    public void givenValidPassword_ShouldReturnTrue()
            throws UserRegistrationException {

        assertTrue(
                user.validatePassword("Password@1")
        );
    }

    @Test
    public void givenInvalidPassword_ShouldThrowException() {

        Exception exception =
                assertThrows(
                        UserRegistrationException.class,

                        () -> user.validatePassword("password")
                );

        assertEquals(
                "Invalid Password",
                exception.getMessage()
        );
    }
}