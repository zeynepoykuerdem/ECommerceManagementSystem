package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
//Checks the accuracy of the search results by comparing the number of returned products.
public class SearchTest {
    private String keyword;
    private Product product = new Product();

    @Before
    public void setUp() throws Exception {
        keyword="Kyrie";
    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
   public void SearchTestPositive() {//test case
        int expected=1;
        int actual= product.searchProducts(keyword).size();
        assertEquals(actual,expected);

    }

    @Test
    public void SearchTestNegative() {//test case
        int expected=0;
        int actual= product.searchProducts(keyword).size();
        assertNotEquals(actual,expected);
    }
}
