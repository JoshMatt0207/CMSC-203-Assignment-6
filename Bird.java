package cmsc203_Assignment6;

import java.util.Objects;

public class Bird implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
	public void move() {
    	System.out.println(name + " the " + species + " flaps its wings and flies.");
    }
    
    @Override
	//makeSound()
    public void makeSound() {
    	System.out.println(name + " chirps melodiously.");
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
	//equals()
		// Check for reference equality
		// Check for null or different class
	// Compare fields for logical equality
    public boolean equals(Object obj) {
    	if(this==obj) return true;
    	if(obj == null || getClass() != obj.getClass()) return false;
    	Bird b=(Bird) obj;
    	return age==b.age &&
    			Objects.equals(name, b.name) &&
    			Objects.equals(species,  b.species) &&
    			Objects.equals(color, b.color);
    }
	
    @Override
	//toString()   
    public String toString() {
    	return String.format("Bird Name: %s\nAge: %d\nSpecies: %s\nColor: %s", name, age, species, color);
    }
  
}
