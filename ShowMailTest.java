package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
// Shows mail if selected in profile settings
public class ShowMailTest {

    private User user = new User();
    String mail;

    @Before
    public void setUp() throws Exception {
        mail = "arda@email.com";
    }



    @Test
    public void testShowUsernamePositive()throws Exception {//test case
        String expected="arda@email.com";
        String actual= user.ShowMail(mail);
        assertEquals(actual,expected);

    }

    @Test
    public void testShowUsernameNegative()throws Exception {//test case
        String expected="logger@outlook.com";
        String actual= user.ShowMail(mail);
        assertNotEquals(actual,expected);

    }
}