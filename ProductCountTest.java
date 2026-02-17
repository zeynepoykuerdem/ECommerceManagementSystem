package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
//Ensures that all products are displayed correctly when the "show products" option is selected.
public class ProductCountTest {
    private Product pro= new Product();
    @Before
    public void setUp() throws Exception {
        int count=15;
    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
    public void testAddPositive() { //Test Case
        int expectedValue=15;
        assertEquals(pro.getProduct(),expectedValue);




    }

    @Test
    public void testAddNegative() {//test case
        int expectedValue=14;
        assertNotSame(pro.getProduct(),expectedValue);

    }

    @Test
    public void getProduct() {
    }
}
