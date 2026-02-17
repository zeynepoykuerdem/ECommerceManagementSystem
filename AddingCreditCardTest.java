package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class AddingCreditCardTest {
    ArrayList<CreditCard> arrayList=new ArrayList<>();
    @Before
    public void setUp() throws Exception {

        CreditCard creditCard=new CreditCard(123,"Buket");
        arrayList.add(creditCard);
    }

    @After
    public void tearDown() throws Exception {
    }



    @Test
    public void testAddPositive() { //Test Case
        ArrayList<CreditCard> expected=User.addingCreditCard(arrayList);
        ArrayList<CreditCard> actual= User.addingCreditCard(new ArrayList<>());
        assertEquals(actual,expected);

    }

    @Test
    public void testAddNegative() {//test case
        ArrayList<CreditCard> ex=new ArrayList<>();
        CreditCard creditCard=new CreditCard(12,"Arda");
        ex.add(creditCard);
        ArrayList<CreditCard> expected=User.addingCreditCard(ex);
        ArrayList<CreditCard> actual= User.addingCreditCard(new ArrayList<>());
        assertNotEquals(actual,expected);
    }

}