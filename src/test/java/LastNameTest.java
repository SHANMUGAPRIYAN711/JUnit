import org.junit.jupiter.api.*;

public class LastNameTest {

    UserRegistration user =
            new UserRegistration();


    @Test
    public void validLastNameTest()
            throws Exception {

        Assertions.assertTrue(

                user.validateLastName(
                        "Priyan"));
    }


    @Test
    public void invalidLastNameTest(){

        Assertions.assertThrows(

                UserRegistrationException.class,

                ()-> user.validateLastName(
                        "pr"));
    }
}