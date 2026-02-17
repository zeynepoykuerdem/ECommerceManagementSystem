package src;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class DeleteCreditCardTest {
    ArrayList<CreditCard> arrayList=new ArrayList<>();
    @Before
    public void setUp() throws Exception {

        CreditCard creditCard=new CreditCard(123,"Buket");
        arrayList.add(creditCard);
    }

    @Test
    public void testDeleteCardPositive() { //Test Case
        String expected="Deleted";
        String actual= User.deleteCreditCard(arrayList);
        assertEquals(actual,expected);

    }

    @Test
    public void testDeleteCardNegative() {//test case
        String expected="Not Deleted";
        String actual= User.deleteCreditCard(arrayList);
        assertNotEquals(actual,expected);
    }
}