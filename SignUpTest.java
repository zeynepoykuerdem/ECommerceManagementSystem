package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
//Tests if the verification that there is already a user with the same username is correct or not.
public class SignUpTest {
    private String username;
    private String password;
    private String email;
    User user = new User();

    @Before
    public void setUp() throws Exception {
        username = "Arda";
        password = "buket18";
        email = "email";
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void testSignUpPositive() { //Test Case
        String expectedName = "Ata";
        String expectedPassword = "buket12";
        String expectedEmail = "ahxjachck";
        String actual = user.signUp(username, password, email);

        assertEquals(actual, user.signUp(expectedName, expectedPassword, expectedEmail));
        // atayi girdiğım zaman böyle bir kullanıcı olmadığı ıçın pass etmesı lazım


    }

    @Test
    public void testSignUpNegative() {//test case
        String expectedName = "Arda";
        String expectedPassword = "buket18";
        String expectedEmail = "email";
        String actual = user.signUp(username, password, email);

        assertNotSame(actual, user.signUp(expectedName, expectedPassword, expectedEmail));
        //ardayı tekrar sıgn etmeye calıstıgımız ıcın faıl etmesı lazım

    }

    @Test
    public void signUp() {
    }
}
