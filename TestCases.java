import org.junit.*;
import static org.junit.Assert.*;

public class TestCases {
    
    private Star star;
    private Body body;

    @Before
    public void setUp(){
        // create star body
        star = new Star(new Vector2D(0,0), new Vector2D(0,0), new Vector2D(0,0), 0, 0);
        body = new Body(new Vector2D(0,0), new Vector2D(10,0), new Vector2D(0,0), 0);
    }

    // test for correct RGB values
    @Test
    public void starTemperatureTest() {
        // testing 0K, 4700K, 10000K, 40005K, and -103K, all verified values from calculator or outside range
        star.setTemperature(5);
        assertEquals("0,0,0", star.getRGB());
        star.setTemperature(4700);
        assertEquals("255,5,189", star.getRGB());
        star.setTemperature(10000);
        assertEquals("201,218,255", star.getRGB());
        star.setTemperature(40005);
        assertEquals("0,0,0", star.getRGB());
        star.setTemperature(-103);
        assertEquals("0,0,0", star.getRGB());
    }

    // test the movement update method for bodies
    @Test
    public void bodyMovementTest(){
        // testing timestep of 1 with an x-axis velocity set to 1, and test setPos method
        body.update(1);
        assertEquals("10.0,0.0", body.getPosComponents());
        body.setPos(-20,-20);
        assertEquals("-20.0,-20.0", body.getPosComponents());
        body.update(1);
        assertEquals("-10.0,-20.0", body.getPosComponents());
    }
}


