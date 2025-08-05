package cmsc203_Assignment6;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

class ArenaJUnitTestStudent {

    private Arena arena;

    @Before
    public void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    public void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor());
        assertEquals(100.0, arena.getLength(), 0.001);
        assertEquals(50.0, arena.getWidth(), 0.001);
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
	//testSetSize()
    public void testSetSize() {
    	arena.setSize(120.5, 60.25);
    	assertEquals(120.5, arena.getLength(), 0.001);
    	assertEquals(60.25, arena.getWidth(), 0.001);
    }

    @Test
	//testSetColor()
    public void testSetColor() {
    	arena.setColor("Red");
    	assertEquals("Red", arena.getColor());
    	
    }


    @Test
	//testSetBuildingType()
    public void testSetBuildingType() {
    	arena.setBuildingType("Main Arena");
    	assertEquals("Main Arena", arena.getBuildingType(), 0.001);
    	
    }
      
    @Test
	//testToString()
    public void testToString() {
    	String expected = String.format("Building Type: %s\nColor: %s\nLength: %.2f\nWidth: %.2f",
                arena.getBuildingType(), arena.getColor(), arena.getLength(), arena.getWidth());
        assertEquals(expected, arena.toString());
    }
    
    
}
