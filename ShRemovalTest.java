package src;

import org.junit.Before;
import org.junit.Test;

import java.sql.SQLException;

import static org.junit.Assert.*;
// Verifies if products are successfully removed from the shopping cart or not.
public class ShRemovalTest {

    private String name;

    @Before
    public void setUp() throws Exception {
        name="Arda";
    }

    @Test
    public void shoppingCartRemoval() {
    }

    @Test
    public void testRemovalPositive()throws Exception  {//test case
        String expected= "Rows affected";
        String actual= User.ShoppingCartRemoval(name);
        assertEquals(actual,expected);

    }

    @Test
    public void testRemovalNegative()throws Exception  {//test case
        String expected= "Rows not affected";
        String actual= User.ShoppingCartRemoval(name);
        assertNotSame(actual,expected);

    }
}
