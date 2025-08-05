package cmsc203_Assignment6;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class LionJUnitTestStudent {

    private Lion lion1;
    private Lion lion2;

    @Before
    public void setUp() {
        lion1 = new Lion("Simba", 5, "Lion", "Golden");
        lion2 = new Lion("King", 8, "Lion", "White");
    }
	
   

    private Lion lion;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    
    @Test
    //testConstructor()
    public void testConstructor() {
    	assertNotNull(lion1);
    	assertNotNull(lion2);
    	assertEquals("Simba", lion1.getName());
    	assertEquals(5, lion1.getAge());
    	
    }

    
    @Test
	//testMove()
    public void testMove() {
    	lion.move();
        String expected = lion1.getName() + " prowls with power.";
    	assertEquals(expected.trim(), outputStream.toString().trim());
    }

    @Test
	//testMakeSound()
    public void testMakeSound() {
    	outputStream.reset();
    	lion.makeSound();  	
        String expected = lion1.getName() + " roars fiercely.";
    	assertEquals(expected.trim(), outputStream.toString().trim());
    }

    @Test
	//testGetName()
    public void testGetName() {
    	assertEquals("Simba", lion.getName());
    }


    @Test
	//testGetAge()
    public void testGetAge() {
    	assertEquals(5, lion.getAge());
    }

    @Test
	//testEquals()
    public void testEquals() {
    	Lion l1=new Lion("Simba", 5, "Lion", "Golden");
    	Lion l2=new Lion("John", 4, "Bear", "Gray");
    	assertTrue(lion.equals(l1));
    	assertFalse(lion.equals(l2));
    }

    @Test
	//testToString()
    
    public void testToString() {
    	String expected = String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s",
                lion.getName(), lion.getAge(), "Lion", "Golden");
    	assertEquals(expected.trim(), lion.toString().trim());
    }

}


