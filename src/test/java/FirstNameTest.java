import org.junit.jupiter.api.*;

public class FirstNameTest {

    UserRegistration user =
            new UserRegistration();


    @Test
    public void validFirstNameTest()
            throws Exception {

        Assertions.assertTrue(

                user.validateFirstName(
                        "Shan"));
    }



    @Test
    public void invalidFirstNameTest(){

        Assertions.assertThrows(

                UserRegistrationException.class,

                ()-> user.validateFirstName(
                        "sh"));
    }

}