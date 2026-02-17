package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
// Shows username if selected in profile settings
public class ShowUsernameTest {

    private User user = new User();
    String username="Arda";

    @Before
    public void setUp() throws Exception {
        username = "Arda";
    }



    @Test
    public void testShowUsernamePositive()throws Exception {//test case
        String expected="Arda";
        String actual= user.ShowUsername(username);
        assertEquals(actual,expected);

    }

    @Test
    public void testShowUsernameNegative()throws Exception {//test case
        String expected="Baran";
        String actual= user.ShowUsername(username);
        assertNotEquals(actual,expected);

    }
}