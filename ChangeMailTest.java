package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;


public class ChangeMailTest {
    //test to see if email has been changed correctly
    String current;
    String neww;
    String username;

    User user = new User();

    @Before
    public void setUp() {
        String username = "buket";
        current= "mail";
        neww= "myemail";
    }


    void tearDown() {
    }

    @Test
    public void changeEmailPositive() {
        String actual=user.changeEmail(neww,username);
        String expected= "myemail";
        assertEquals(actual,expected);
    }
//is it succesfull?

    @Test
    public void changeEmailNegative() {
        String actual=user.changeEmail(neww,current);
        String expected= "email";
        assertNotSame(actual,expected);
    }

}