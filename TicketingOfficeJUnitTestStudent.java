package cmsc203_Assignment6;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class TicketingOfficeJUnitTestStudent {

    private TicketingOffice office;


    @Before
    public void setUp() {
        office= new TicketingOffice("Red", 20.0, 10.0);
    }

    @Test
    public void testConstructorAndInitialValues() {
        assertEquals("Red", office.getColor());
        assertEquals(20.0, office.getLength(), 0.001);
        assertEquals(10.0, office.getWidth(), 0.001);
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
	//testSetSize()
    public void testSetSize() {
    	office.setSize(30.0, 15.0);
    	assertEquals(30.0, office.getLength(), 0.001);
    	assertEquals(15.0, office.getWidth(), 0.001);
    }

    @Test
	//testSetColor()
    public void testSetColor() {
    	office.setColor("Green");
    	assertEquals("Green", office.getColor());
    	
    }


    @Test
	//testSetBuildingType()
    public void testSetBuildingType() {
    	office.setBuildingType("Box Office");
    	assertEquals("Box Office", office.getBuildingType(), 0.001);
    	
    }
      
    @Test
	//testToString()
    public void testToString() {
    	String expected = String.format("Building Type: %s\nColor: %s\nLength: %.2f\nWidth: %.2f",
                office.getBuildingType(), office.getColor(), office.getLength(), office.getWidth());
        assertEquals(expected.trim(), office.toString().trim());
    }
    




    
    
}
