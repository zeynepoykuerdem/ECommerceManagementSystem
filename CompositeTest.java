package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class CompositeTest {

    @Before
    public void setUp() throws Exception {

    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
    public void CompositePositive() throws InterruptedException {//test case
        String expected="Successfully delivered";
        String actual= new NotificationSystem().composite();
        assertEquals(actual,expected);

    }

    @Test
    public void CompositeNegative() throws InterruptedException {//test case
        String expected="Delivery unsuccessful";
        String actual= new NotificationSystem().composite();
        assertNotSame(actual,expected);

    }



}