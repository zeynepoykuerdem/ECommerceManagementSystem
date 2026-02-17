package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
//Checks to see if the products are filtered right by the given parameters.
public class filterByPriceTest {
    private Product product = new Product();
    private int min, max;

    @Before
    public void setUp() throws Exception {
        min = 2700;
        max = 10000;
    }

    @After
    public void tearDown() throws Exception {
    }

    @Test
    public void filterByPricePositive() {//test case
        int expectedMin=2700;
        int expectedMax=10000;
        int actual = product.filterByPrice(min, max).size();
        assertEquals(actual, product.filterByPrice(expectedMin,expectedMax).size());
    }

    @Test
    public void filterByPriceNegative() {//test case
        int expectedMin = 10000;
        int expectedMax = 200000;
        int actual = product.filterByPrice(min, max).size();
        assertNotSame(actual,product.filterByPrice(expectedMin, expectedMax).size());
//It should  not display anything since the min price is too high
    }

    @Test
    public void filterByPrice() {
    }
}
