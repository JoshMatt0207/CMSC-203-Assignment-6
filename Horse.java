package cmsc203_Assignment6;

import java.util.Objects;

public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
    	System.out.println(name + " gallops gracefully.");
    }
	
    @Override
	//makeSound()
    public void makeSound() {
    	System.out.println(name + " neighs loudly");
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
    	Horse h=(Horse) obj;
    	return age==h.age &&
    			Objects.equals(name, h.name) &&
    			Objects.equals(species,  h.species) &&
    			Objects.equals(color, h.color);
    }
    
    @Override
	//toString()
    public String toString() {
    	return String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s", name, age, species, color);
    }
 
}
