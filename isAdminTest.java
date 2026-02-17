package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
//Checks whether the selected user is an admin or not.
public class isAdminTest {
    private String username;
    private String password;
    User user=new User();
    @Before
    public void setUp() throws Exception {
        username="Arda";
        password="buket18";
    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
    public void isAdminPositive() { //Test Case
        String expectedName = "Arda";
        String expectedPassword = "buket18";
        boolean expectedValue= false;

        boolean actual = user.isAdmin(username, password);

        assertEquals(actual,expectedValue);
        // atayi girdiğım zaman böyle bir kullanıcı olmadığı ıçın pass etmesı lazım


    }

    @Test
    public void isAdminNegative() {//test case
        String expectedName = "Arda";
        String expectedPassword = "buket18";

        boolean expectedValue=true;
        boolean actual = user.isAdmin(username, password);

        assertNotSame(actual, expectedValue);
        //ardayı tekrar sıgn etmeye calıstıgımız ıcın faıl etmesı lazım

    }

    @Test
    public void isAdmin() {
    }
}
