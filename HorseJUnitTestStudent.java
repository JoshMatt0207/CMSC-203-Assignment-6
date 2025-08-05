package cmsc203_Assignment6;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;


class HorseJUnitTestStudent {

	private Horse horse;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        horse = new Horse("Spirit", 5, "Palomino", "Golden");
        System.setOut(new PrintStream(outputStream));
    }

    @Test
	//testMove()
    public void testMove() {
    	horse.move();
        String expected = horse.getName() + " gallops gracefully.";
    	assertEquals(expected.trim(), outputStream.toString().trim());
    }

    @Test
	//testMakeSound()
    public void testMakeSound() {
    	outputStream.reset();
    	horse.makeSound();  	
        String expected = horse.getName() + " neighs loudly";
    	assertEquals(expected.trim(), outputStream.toString().trim());
    }

    @Test
	//testGetName()
    public void testGetName() {
    	assertEquals("Spirit", horse.getName());
    }


    @Test
	//testGetAge()
    public void testGetAge() {
    	assertEquals(5, horse.getAge());
    }

    @Test
	//testEquals()
    public void testEquals() {
    	Horse h1=new Horse("Spirit", 5, "Palomino", "Golden");
    	Horse h2=new Horse("Jack", 4, "Gold", "Black");
    	assertTrue(horse.equals(h1));
    	assertFalse(horse.equals(h2));
    }

    @Test
	//testToString()
    
    public void testToString() {
    	String expected = String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s",
                horse.getName(), horse.getAge(), "Palomino", "Golden");
    	assertEquals(expected.trim(), horse.toString().trim());
    }

}
