package src;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class DisplayPaymentTest {



    @Before
    public void setUp() throws Exception {

    }

    @Test
    public void testDeleteCardPositive() throws InterruptedException { //Test Case
        String expected="Thanks for your payment.";
        String actual= User.displayPayment();
        assertEquals(actual,expected);

    }

    @Test
    public void testDeleteCardNegative() throws InterruptedException {//test case
        String expected="No payment.";
        String actual= User.displayPayment();
        assertNotEquals(actual,expected);
    }
}