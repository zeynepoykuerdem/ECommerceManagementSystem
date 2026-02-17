package src;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class DisplayCreditCardTest {

    ArrayList<CreditCard> arrayList=new ArrayList<>();
    @Before
    public void setUp() throws Exception {

        CreditCard creditCard=new CreditCard(123,"Buket");
        arrayList.add(creditCard);
    }

    @Test
    public void testDisplayCardPositive() { //Test Case
        ArrayList<CreditCard> expected=User.displayCreditCard(arrayList);
        ArrayList<CreditCard> actual= User.displayCreditCard(new ArrayList<>());
        assertEquals(actual,expected);

    }

    @Test
    public void testDisplayCardNegative() {//test case
        ArrayList<CreditCard> ex=new ArrayList<>();
        CreditCard creditCard=new CreditCard(12,"Arda");
        ex.add(creditCard);
        ArrayList<CreditCard> expected=User.displayCreditCard(ex);
        ArrayList<CreditCard> actual= User.displayCreditCard(new ArrayList<>());
        assertNotEquals(actual,expected);
    }


}