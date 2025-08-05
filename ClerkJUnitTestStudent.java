package cmsc203_Assignment6;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;


public class ClerkJUnitTestStudent {

	private Clerk clerk;
	@Before
	public void setUp() {
		clerk=new Clerk("John Brown", 35, 10, "Office Manager");
	}
	
    @Test
    public void testConstructorAndInheritedGetters() {
        // Create an instance of Acrobatic
       assertEquals("John Brown", clerk.getName());
       assertEquals(35, clerk.getAge());
       assertEquals(10, clerk.getYearsWorked());
       assertEquals("Office Manager", clerk.getJob());

        // Test inherited fields and getters
        
    }

    @Test
    public void testToString() {
        Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");
        // Expected output 
        String expected = "Name: John Brown\nAge: 35\nYears Worked: 10\nJob: Office Manager";
        assertEquals(expected, clerk.toString());
    }

}
