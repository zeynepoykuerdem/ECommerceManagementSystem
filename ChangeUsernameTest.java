package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

public class ChangeUsernameTest {
    //if username is changed correctly
    String current;
    String neww;
    User user = new User();

    @Before
    public void setUp() {
        current= "Serra";
        neww= "buke";
    }

    void tearDown() {
    }

    @Test
    public void changeUsernamePositive() {
        String actual=user.changeUsername(neww,current);
        String expected= "buke";
        assertEquals(actual,expected);
    }
//the result should be as given

    @Test
    public void changeUsernameNegative() {
        String actual=user.changeUsername(neww,current);
        String expected= "Alie";
        assertNotSame(actual,expected);
    }
//any other result is not allowed

}
