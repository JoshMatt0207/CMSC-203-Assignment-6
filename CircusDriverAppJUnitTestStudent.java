package cmsc203_Assignment6;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;
import java.util.Scanner;



class CircusDriverAppJUnitTestStudent {
    private Circus circus;

    @Before
    public void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    //testAddBird() 
    public void testAddBird() {
    	Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
    	circus.addAnimal(bird);
    	List<Animal> animals = circus.getAnimals();
    	assertEquals(1, animals.size());
    	assertTrue(animals.get(0) instanceof Bird);
    	assertEquals("Tweety", animals.get(0).getName());
    
    }

    

    @Test
    //testDisplayAnimals() 
    public void testDisplayAnimals() {
    	circus.addAnimal(new Dog("Buddy", 5, "Beagle", "Brown"));
    	circus.addAnimal(new Bird("Rio", 3, "Parrot", "Green"));
    	
    	try {
    		circus.displayAllAnimals();
    	}
    	catch(Exception e){
    		fail("Display all animals should not throw an exception");
    	}
    }

    @Test
    //testSortAnimalsByAge() 
    public void testSortAnimalsByAge() {
    	circus.addAnimal(new Dog("Zoe", 5, "Beagle", "Brown"));
        circus.addAnimal(new Dog("Max", 3, "Poodle", "White"));
        circus.sortAnimalsByAge();
        List <Animal> animals=circus.getAnimals();
        assertEquals("Max", animals.get(0).getName());
        assertEquals("Zoe", animals.get(1).getName());

    }

    @Test
    //testSortAnimalsByName()
    public void testSortAnimalsByName() {
    	circus.addAnimal(new Dog("Zoe", 5, "Beagle", "Brown"));
        circus.addAnimal(new Dog("John", 3, "Poodle", "White"));
        circus.sortAnimalsByName();
        List <Animal> animals=circus.getAnimals();
        assertEquals("John", animals.get(0).getName());
        assertEquals("Zoe", animals.get(1).getName());

    } 

    @Test
    //testSearchAnimalByName() 
    public void testSearchAnimalByName(){
    	circus.addAnimal(new Dog("Max", 4, "Labrador", "Black"));
        circus.searchAnimalByName("Max");
        
    }

     @Test
    //testAddAndDisplayTickets() 
     public void testAddAndDisplayTickets() {
    	 Ticket ticket=circus.generateTicket("Monday", 50.0, 25);
    	 assertNotNull(ticket);
    	 List <Ticket> tickets=circus.getTickets();
    	 assertEquals(1, tickets.size());
    	 assertEquals(ticket, tickets.get(0));
     }
}



