package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class AddingMethodTest {
    private String Model;
    private String Name;
    private int price;
    User user = new User();
    @Before
    public void setUp() throws Exception {
        Name="Converse";
        Model="Stars";
        price=3500;
    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
    public void testAddPositive() { //Test Case

        String expectedValue="Added";

        String actual = user.add();

        assertEquals(actual,expectedValue);



    }

    @Test
    public void testAddNegative() {//test case
        String expectedValue="Not Added";

        String actual = user.add();

        assertNotSame(actual,expectedValue);

    }

    @Test
    public void add() {
    }
}