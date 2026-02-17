package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ChangePasswordTest {

    //test to see if password has been changed correctly
    String current;
    String neww;
    String username;

    User user = new User();

    @Before
    public void setUp() {
        String username = "buket";
        current= "1234";
        neww= "buket19";
    }


    @Test
    public void changePassword() {
    }

    @Test
    public void ChangePasswordPositive() {
        String actual= String.valueOf(user.changePassword(neww,username));
        String expected= "buket19";
        assertEquals(actual,expected);
    }
// the result should be true

    @Test
    public void ChangePasswordNegative() {
        String actual= String.valueOf(user.changePassword(neww,current));
        String expected= "buket18";
        assertNotSame(actual,expected);
    }
}