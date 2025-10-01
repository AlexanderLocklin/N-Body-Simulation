import java.awt.Color;
import java.awt.Graphics;

/*
 * Represents a planet in the n-body simulation, a subclass of body
 * @author Alexander Locklin
 */
public class Planet extends Body{
    private int red;
    private int green;
    private int blue;

    /*
     * creates a new planet with all the parameters from body, as well as red, green, and blue values, this is essentially a body with a set colour value
     * @param pos the position Vector2D of the planet
     * @param vel the velocity Vector2D of the planet
     * @param acc the acceleration Vector2D of the planet
     * @param mass the mass of the planet
     * @param red the red integer value
     * @param green the green integer value
     * @param blue the blue integer value
     */
    public Planet(Vector2D pos, Vector2D vel, Vector2D acc, double mass, int red, int green, int blue){
        super(pos, vel, acc, mass);
        this.red = red;
        this.green = green;
        this.blue = blue;
    }

    /*
     * Draws the planet on the current pannel with colour based on given RGB values
     * @param g the java graphics object for the current pannel
     * @param WIDTH the width of the current pannel
     * @param HEIGHT the height of the current pannel
     * @param panX the amount of panning in the x axis
     * @param panY the amount of panning in the y axis
     * @param scale the amount of scaling for zooming functionality
     */
    public void draw(Graphics g, int WIDTH, int HEIGHT, int panX, int panY, double scale){
        int x = (int)super.getPos().getComponents()[0];
        int y = (int)super.getPos().getComponents()[1];
        g.setColor(new Color(this.red,this.green,this.blue));
        int radius = Math.max((int)(Math.cbrt((3 * super.getMass()) / (4 * Math.PI))/scale),1);
        g.fillOval((int)(x/scale+(WIDTH/2)*(1-1/scale)-(radius/2))+panX,(int)(y/scale+(HEIGHT/2)*(1-1/scale)-(radius/2))+panY,radius, radius);
    }
}
