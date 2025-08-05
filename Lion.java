package cmsc203_Assignment6;

import java.util.Objects;

public class Lion implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
	//move()
    public void move() {
    	System.out.println(name + " prowls with power.");
    }
	
    @Override
	//makeSound()
    public void makeSound() {
    	System.out.println(name + " roars fiercely.");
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
    	Lion l=(Lion) obj;
    	return age==l.age &&
    			Objects.equals(name, l.name) &&
    			Objects.equals(species,  l.species) &&
    			Objects.equals(color, l.color);
    }
    
    @Override
	//toString()
    public String toString() {
    	return String.format("Name: %s\nAge: %d\nSpecies: %s\nColor: %s", name, age, species, color);
    }

}
