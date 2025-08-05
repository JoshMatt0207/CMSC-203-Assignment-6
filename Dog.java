package cmsc203_Assignment6;

import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
    	System.out.println(name + " runs around excitedly!");
    }
	
    @Override
	//makeSound()
    public void makeSound() {
    	System.out.println(name + " barks loudly!");
    }
    

    @Override
	//getName()
    public String getName() {
    	return name;
    }
	
    @Override
	//getAge()
    public int getAge() {
    	return age;
    }

    @Override
	//clone()
    public Dog clone() {
    	return new Dog(name, age, species, color);
    }
    

    @Override
	//equals()
		// Check for reference equality
		// Check for null or different class
		// Compare fields for logical equality
    public boolean equals(Object obj) {
    	if(this==obj) return true;
    	if(obj == null || getClass() != obj.getClass()) return false;
    	Dog d=(Dog) obj;
    	return age==d.age &&
    			Objects.equals(name, d.name) &&
    			Objects.equals(species,  d.species) &&
    			Objects.equals(color, d.color);
    }

    @Override
	//toString() 
    public String toString() {
    	return String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s", name, age, species, color);
    }
    
}    
