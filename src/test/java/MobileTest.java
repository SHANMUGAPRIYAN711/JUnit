import org.junit.jupiter.api.*;

public class MobileTest {

    UserRegistration user =
            new UserRegistration();


    @Test
    public void validMobileTest()
            throws Exception {

        Assertions.assertTrue(

                user.validateMobile(
                        "91 9876543210"));
    }


    @Test
    public void invalidMobileTest(){

        Assertions.assertThrows(

                UserRegistrationException.class,

                ()-> user.validateMobile(
                        "91999"));
    }

}