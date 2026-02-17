package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
// Ensures that selected products are added to the shopping cart correctly.
public class ShoppingCardTest {

    Product product=new Product();
    String username="Arda";

    @Before
    public void setUp() throws Exception {
    }

    @Test
    public void shoppingCard() {
    }


    @Test
    public void testShoppingCardPositive()throws Exception {//test case
        String expected="Product added in shoppingcard";
        String actual= User.ShoppingCard(product,username);
        assertEquals(actual,expected);

    }

    @Test
    public void testShoppingCardNegative() throws Exception  {//test case
        String expected="Product not added to the shoppingcard.";
        String actual= User.ShoppingCard(product,username);
        assertNotSame(actual,expected);

    }
}
