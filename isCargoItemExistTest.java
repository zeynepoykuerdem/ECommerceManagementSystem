package src;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class isCargoItemExistTest {
    NotificationSystem notificationSystem=new NotificationSystem();
    String itemID;
    String location;
    @Before
    public void setUp() throws Exception {
        itemID="K20190601015";
        location="Istanbul";
        notificationSystem.updateCargoLocation(itemID,location);
    }

    @After
    public void tearDown() throws Exception {
    }
    @Test
    public void isCargoItemExistPositive() {//test case
        Boolean expected = true;
        Boolean actual = notificationSystem.isCargoItemExists(itemID);
        assertEquals(actual,expected);
    }

    @Test
    public void isCargoItemExistNegative() {//test case
        Boolean expected= false;
        Boolean actual= notificationSystem.isCargoItemExists(itemID);
        assertNotSame(actual,expected);

    }

    @Test
    public void isCargoItemExists() {
    }
}