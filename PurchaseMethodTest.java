package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;
//Validates the correctness of the total price of the products.
public class PurchaseMethodTest {

    private String userName;

    @Before
    public void setUp() throws Exception {
        userName="Arda";
    }

    @Test
    public void purchaseMethod() {
    }


    @Test
    public void testPurchasePositive() throws Exception {//test case
        double expected= 350.0;
        double actual= new User().purchaseMethod(userName);
        assertEquals(actual,expected);

    }



    @Test
    public void testPurchaseNegative()throws Exception  {//test case
        double expected= 887.0;
        double actual= new User().purchaseMethod(userName);
        assertEquals(actual,expected);

    }
}
