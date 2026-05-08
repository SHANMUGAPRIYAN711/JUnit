package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserRegistrationTest {

    UserRegistration user =
            new UserRegistration();

    @Test
    public void givenValidFirstName_ShouldReturnTrue() {

        assertTrue(
                user.validateFirstName("Shan")
        );
    }

    @Test
    public void givenInvalidFirstName_ShouldReturnFalse() {

        assertFalse(
                user.validateFirstName("shan")
        );
    }

    @Test
    public void givenValidEmail_ShouldReturnTrue() {

        assertTrue(
                user.validateEmail("abc@yahoo.com")
        );
    }

    @Test
    public void givenInvalidEmail_ShouldReturnFalse() {

        assertFalse(
                user.validateEmail("abc@.com")
        );
    }
}