package org.example;

public class UserRegistration {

    public boolean validateFirstName(String firstName) {

        return firstName.matches(
                "^[A-Z][a-z]{2,}$"
        );
    }

    public boolean validateEmail(String email) {

        return email.matches(
                "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$"
        );
    }
}