package src;

import com.mysql.cj.x.protobuf.MysqlxExpr;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;
//Tests the simultaneous functionality of searching and filtering products. Users can both search and filter products at the same time.
public class searchAndFilterProductTest {
    private Product product = new Product();
    private int min, max;
    private String keyword;
    @Before
    public void setUp() throws Exception {
        min = 23;
        max = 3000;
        keyword="K";
    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
    public void searchAndFilterProductTestPositive() {//test case
        int expected=5;
        int actual= product.searchAndFilterProducts(keyword,min,max).size();
        assertEquals(actual,expected);


    }

    @Test
    public void searchAndFilterProductTestNegative() {//test case
        int expected=0;
        int actual= product.searchAndFilterProducts(keyword,min,max).size();
        assertNotSame(actual,expected);
    }
    @Test
    public void searchAndFilterProducts() {
    }
}
