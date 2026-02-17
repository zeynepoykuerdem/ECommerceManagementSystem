package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class DisplayAdminMenuTest {

    String msg;

    @Before
    public void setUp() throws Exception {
        msg="Admin Menu";
    }

    @Test
    public void displayAdminMenu() {
    }

    @Test
    public void testDisplayAdminMenu()throws Exception { //test case
        String expected=msg;
        String actual= User.DisplayAdminMenu();
        assertEquals(actual,expected);

    }

    @Test
    public void testDisplayAdminNegative() throws Exception  {//test case
        String expected="Customer Menu";
        String actual= User.DisplayAdminMenu();
        assertNotSame(actual,expected);

    }

}