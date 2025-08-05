package cmsc203_Assignment6;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class AcrobaticJUnitTestStudent {

	private Acrobatic acrobatic;
	@Before
	public void setUp() {
		acrobatic=new Acrobatic("Mike Bell", 30, 8, "Trapeze Artist");
	}
	
    @Test
    public void testConstructorAndInheritedGetters() {
        // Create an instance of Acrobatic
       assertEquals("Mike Bell", acrobatic.getName());
       assertEquals(30, acrobatic.getAge());
       assertEquals(8, acrobatic.getYearsWorked());
       assertEquals("Trapeze Artist", acrobatic.getJob());

        // Test inherited fields and getters
        
    }

    @Test
    public void testToString() {
        Acrobatic acrobatic = new Acrobatic("Alice Brown", 35, 12, "Fire Breather");
        // Expected output 
        String expected = "Name: Alice Brown\nAge: 35\nYears Worked: 12\nJob: Fire Breather";
        assertEquals(expected, acrobatic.toString());
    }

}
