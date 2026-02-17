package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class DisplayCustomerMenuTest {

    String msg;


    @Before
    public void setUp() throws Exception {
        msg="Customer Menu";
    }

    @Test
    public void displayCustomerMenu() {
    }

    @Test
    public void testDisplayCustomerMenu()throws Exception { //test case
        String expected=msg;
        String actual= User.DisplayCustomerMenu();
        assertEquals(actual,expected);

    }

    @Test
    public void testDisplayCustomerNegative() throws Exception  {//test case
        String expected="Admin Menu";
        String actual= User.DisplayCustomerMenu();
        assertNotSame(actual,expected);

    }
}