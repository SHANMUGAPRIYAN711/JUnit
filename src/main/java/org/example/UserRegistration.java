package org.example;

public class UserRegistration {

    // FIRST NAME

    public boolean validateFirstName(String firstName)
            throws UserRegistrationException {

        if (firstName.matches(
                "^[A-Z][a-z]{2,}$")) {

            return true;
        }

        throw new UserRegistrationException(
                "Invalid First Name");
    }

    // LAST NAME

    public boolean validateLastName(String lastName)
            throws UserRegistrationException {

        if (lastName.matches(
                "^[A-Z][a-z]{2,}$")) {

            return true;
        }

        throw new UserRegistrationException(
                "Invalid Last Name");
    }

    // EMAIL

    public boolean validateEmail(String email)
            throws UserRegistrationException {

        if (email.matches(
                "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$")) {

            return true;
        }

        throw new UserRegistrationException(
                "Invalid Email");
    }

    // MOBILE NUMBER

    public boolean validateMobile(String mobile)
            throws UserRegistrationException {

        if (mobile.matches(
                "^[0-9]{2}\\s[0-9]{10}$")) {

            return true;
        }

        throw new UserRegistrationException(
                "Invalid Mobile Number");
    }

    // PASSWORD

    public boolean validatePassword(String password)
            throws UserRegistrationException {

        if (password.matches(
                "^(?=.*[A-Z])(?=.*[0-9])(?=[^@#$%^&+=]*[@#$%^&+=][^@#$%^&+=]*$)[A-Za-z0-9@#$%^&+=]{8,}$")) {

            return true;
        }

        throw new UserRegistrationException(
                "Invalid Password");
    }
}