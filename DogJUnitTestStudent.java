package cmsc203_Assignment6;

import static org.junit.Assert.*;
import org.junit.Before;
import org.junit.After;
import org.junit.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class DogJUnitTestStudent {

	private Dog dog;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        dog = new Dog("Buddy", 5, "Golden Retriever", "Golden");
        System.setOut(new PrintStream(outputStream));
    }

    @Test
	//testMove()
    public void testMove() {
    	dog.move();
    	String actualOutput = outputStream.toString().trim();
        String expected = dog.getName() + " runs around excitedly!";
    	assertEquals(expected, actualOutput);
    }

    @Test
	//testMakeSound()
    public void testMakeSound() {
    	outputStream.reset();
    	dog.makeSound();
    	String actualOutput = outputStream.toString().trim();
        String expected = dog.getName() + " barks loudly!";
    	assertEquals(expected, actualOutput);
    }

    @Test
	//testGetName()
    public void testGetName() {
    	assertEquals("Buddy", dog.getName());
    }


    @Test
	//testGetAge()
    public void testGetAge() {
    	assertEquals(5, dog.getAge());
    }

    @Test
	//testEquals()
    public void testEquals() {
    	Dog d1=new Dog("Buddy", 5, "Golden Retriever", "Golden");
    	Dog d2=new Dog("Max", 4, "Bulldog", "Brown");
    	assertTrue(dog.equals(d1));
    	assertFalse(dog.equals(d2));
    }

    @Test
	//testToString()
    
    public void testToString() {
    	String expected = String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s",
                dog.getName(), dog.getAge(), dog.getSpecies(), dog.getColor());
    	assertEquals(expected, dog.toString());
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

    @Test
	//testClone()
    public void testClone() {
    	Dog clonedDog=dog.clone();
    	assertNotSame(dog, clonedDog);
    	assertEquals(dog.getName(), clonedDog.getName());
    	assertEquals(dog.getAge(), clonedDog.getAge());
    	assertEquals(dog.toString(), clonedDog.toString());
    }
    
}
