package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class DisplayProfileSettingsTest {

    @Test
    public void displayProfileSettingMenu() {
    }

    String msg;

    @Before
    public void setUp() throws Exception {
        msg="Profile Settings";
    }

    @Test
    public void testDisplayProfileSettingMenuPositive()throws Exception { //test case
        String expected=msg;
        String actual= User.DisplayProfileSettingMenu();
        assertEquals(actual,expected);

    }

    @Test
    public void testDisplayProfileSettingMenuNegative() throws Exception  {//test case
        String expected="Customer Menu";
        String actual= User.DisplayProfileSettingMenu();
        assertNotSame(actual,expected);

    }
}