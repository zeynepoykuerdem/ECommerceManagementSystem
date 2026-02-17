package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotSame;

public class DeleteUserTest {

    //test to see if user is deleted
    String password;
    String email;
    String username;

    User user = new User();

    @Before
    public void setUp() {
        String username = "Alpero";
        email= "email";
        password= "buket18";
    }

    void tearDown() {
    }

    @Test
    public void DeleteUserTestPositive() {
        boolean actual= Boolean.parseBoolean(User.deleteUser(username,password,email));
        boolean expected= false;
        assertEquals(actual,expected);
    }
// the result should be true

    @Test
    public void DeleteUserTestNegative() {
        boolean actual= Boolean.parseBoolean(User.deleteUser(username,password,email));
        boolean expected= true;
        assertNotSame(actual,expected);
    }
//false is not allowed

}