package src;

import src.User;

import static org.junit.Assert.*;
//Checks the accuracy of the username, password, and email provided by the user.
public class LoginTest {

    private String name, pass;

    @org.junit.Before
    public void setUp() throws Exception {
        name="Arda";
        pass="buket18";

    }

    @org.junit.After
    public void tearDown() throws Exception {
    }

    @org.junit.Test
    public void login() {

    }

    @org.junit.Test
    public void testLoginPositive(){//test case
        String expected="Login Successful";
        String actual= new User().login(name,pass);
        assertEquals(actual,expected);

    }

    @org.junit.Test
    public void testLoginNegative(){//test case
        String expected="Invalid username or password.";
        String actual= new User().login(name,pass);
        assertNotSame(actual,expected);

    }



}
