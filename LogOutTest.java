package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

public class LogOutTest {

    String msg;

    @Before
    public void setUp() throws Exception {
        msg="Logging Out";
    }

    @Test
    public void testLogOutPositive()throws Exception { //test case
        String expected=msg;
        String actual= User.logOut();
        assertEquals(actual,expected);

    }

    @Test
    public void testLogOutNegative() throws Exception  {//test case
        String expected="No logging out";
        String actual= User.logOut();
        assertNotSame(actual,expected);

    }


}