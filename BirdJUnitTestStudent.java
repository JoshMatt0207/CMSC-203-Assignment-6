package cmsc203_Assignment6;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BirdJUnitTestStudent {

    private Bird bird;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow");
        System.setOut(new PrintStream(outputStream));
    }

    @Test
	//testMove()
    public void testMove() {
    	bird.move();
    	String expectedOutput="Tweety the Canary flaps its wings and flies." + System.lineSeparator();
    	assertEquals(expectedOutput, outputStream.toString());
    }

    @Test
	//testMakeSound()
    public void testMakeSound() {
    	bird.makeSound();
    	String expectedOutput="Tweety chirps melodiously." + System.lineSeparator();
    	assertEquals(expectedOutput, outputStream.toString());
    }

    @Test
	//testGetName()
    public void testGetName() {
    	assertEquals("Tweety", bird.getName());
    }


    @Test
	//testGetAge()
    public void testGetAge() {
    	assertEquals(2, bird.getAge());
    }

    @Test
	//testEquals()
    public void testEquals() {
    	Bird b1=new Bird("Tweety", 2, "Canary", "Yellow");
    	Bird b2=new Bird("Joe", 8, "Cardinal", "Red");
    	assertTrue(bird.equals(b1));
    	assertFalse(bird.equals(b2));
    }

    @Test
	//testToString()
    
    public void testToString() {
    	String expected="Bird [Name: Tweety\nAge: 2\nSpecies: Canary\nColor: Yellow]";
    	assertEquals(expected, bird.toString());
    }

    @Before
    void resetOutputStream() {
        outputStream.reset();
    }

    @After
    void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }
}
