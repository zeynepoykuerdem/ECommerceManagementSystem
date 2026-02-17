package src;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class getProductTest {

    @Test
    public void getProductName() {
    }

    Product product1=new Product();

    @Before
    public void setUp() throws Exception {

        product1.setProductName("buk");
    }


    @Test
    public void testDisplayCustomerMenu() throws Exception { //test case
        Product product=new Product();
        product.setProductName("buk");
        String expected= product.getProductName();
        String actual= product1.getProductName();
        assertEquals(actual,expected);

    }

    @Test
    public void testDisplayCustomerNegative() throws Exception  {//test case
        Product product=new Product();
        product.setProductName("alpero");
        String expected= product.getProductName();
        String actual= product1.getProductName();
        assertNotEquals(actual,expected);
    }
}