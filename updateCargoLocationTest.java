package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class updateCargoLocationTest {
String itemID;
String location;
    @Before
    public void setUp() throws Exception {
        itemID="K20190601015";
        location="Istanbul";

    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
    public void updateCargoLocationPositive() {
        String expected="Cargo location is updated";//test case
        String actual= new NotificationSystem().updateCargoLocation(itemID,location);
        assertEquals(actual,expected);

    }

    @Test
    public void updateCargoLocationNegative() {//test case
        String expected="";
        String actual= new NotificationSystem().sendNotifications(itemID,location);
        assertNotSame(actual,expected);

    }
    @Test
    public void updateCargoLocation() {
    }
}