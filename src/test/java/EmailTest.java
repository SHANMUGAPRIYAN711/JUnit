import org.junit.jupiter.api.*;

public class EmailTest {

    UserRegistration user =
            new UserRegistration();


    @Test
    public void validEmailTest()
            throws Exception {

        Assertions.assertTrue(

                user.validateEmail(
                        "abc.xyz@bl.co.in"));
    }


    @Test
    public void invalidEmailTest(){

        Assertions.assertThrows(

                UserRegistrationException.class,

                ()-> user.validateEmail(
                        "abc@.com"));
    }

}