import org.junit.jupiter.api.*;

public class PasswordTest {

    UserRegistration user =
            new UserRegistration();


    @Test
    public void validPasswordTest()
            throws Exception {

        Assertions.assertTrue(

                user.validatePassword(
                        "Password@1"));
    }


    @Test
    public void invalidPasswordTest(){

        Assertions.assertThrows(

                UserRegistrationException.class,

                ()-> user.validatePassword(
                        "pass"));
    }

}