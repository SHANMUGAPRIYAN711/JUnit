public class UserRegistrationMain {

    public static void main(String[] args) {

        UserRegistration user =
                new UserRegistration();

        try {

            System.out.println(
                    user.validateFirstName(
                            "Shan"));

            System.out.println(
                    user.validateLastName(
                            "Priyan"));

            System.out.println(
                    user.validateEmail(
                            "abc.xyz@bl.co.in"));

            System.out.println(
                    user.validateMobile(
                            "91 9876543210"));

            System.out.println(
                    user.validatePassword(
                            "Password@1"));

        }

        catch(Exception e){

            System.out.println(
                    e.getMessage());
        }

    }
}