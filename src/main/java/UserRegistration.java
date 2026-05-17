public class UserRegistration {

    IUserValidation firstNameValidator =
            firstName ->
                    firstName.matches(
                            "^[A-Z][a-z]{2,}$");


    IUserValidation lastNameValidator =
            lastName ->
                    lastName.matches(
                            "^[A-Z][a-z]{2,}$");


    IUserValidation emailValidator =
            email ->
                    email.matches(
                            "^[a-zA-Z0-9]+([._+-][a-zA-Z0-9]+)*@[a-zA-Z0-9]+\\.[a-zA-Z]{2,}(\\.[a-zA-Z]{2,})?$");


    IUserValidation mobileValidator =
            mobile ->
                    mobile.matches(
                            "^[0-9]{2}\\s[0-9]{10}$");


    IUserValidation passwordValidator =
            password ->
                    password.matches(
                            "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@#$%^&+=!]).{8,}$");



    public boolean validateFirstName(
            String firstName)

            throws UserRegistrationException {

        if(firstNameValidator.validate(
                firstName))

            return true;

        throw new UserRegistrationException(

                UserRegistrationException
                        .ExceptionType
                        .INVALID_FIRSTNAME,

                "Invalid First Name");
    }



    public boolean validateLastName(
            String lastName)

            throws UserRegistrationException {

        if(lastNameValidator.validate(
                lastName))

            return true;

        throw new UserRegistrationException(

                UserRegistrationException
                        .ExceptionType
                        .INVALID_LASTNAME,

                "Invalid Last Name");
    }



    public boolean validateEmail(
            String email)

            throws UserRegistrationException {

        if(emailValidator.validate(
                email))

            return true;

        throw new UserRegistrationException(

                UserRegistrationException
                        .ExceptionType
                        .INVALID_EMAIL,

                "Invalid Email");
    }



    public boolean validateMobile(
            String mobile)

            throws UserRegistrationException {

        if(mobileValidator.validate(
                mobile))

            return true;

        throw new UserRegistrationException(

                UserRegistrationException
                        .ExceptionType
                        .INVALID_MOBILE,

                "Invalid Mobile");
    }



    public boolean validatePassword(
            String password)

            throws UserRegistrationException {

        if(passwordValidator.validate(
                password))

            return true;

        throw new UserRegistrationException(

                UserRegistrationException
                        .ExceptionType
                        .INVALID_PASSWORD,

                "Invalid Password");
    }

}
