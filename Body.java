import java.awt.Color;
import java.awt.Graphics;

/*
 * Represents a body in the n-body simulation
 * @author Alexander Locklin
 */

public class Body {
    private Vector2D pos;
    private Vector2D vel;
    private Vector2D acc;
    private double mass;

    /*
     * creates a new body object with position, velocity, acceleration, and mass
     * @param pos the position vector of the body
     * @param vel the velocity vector of the body
     * @param acc the acceleration vector of the body
     * @param mass the mass of the body
     */

    public Body(Vector2D pos, Vector2D vel, Vector2D acc, double mass){
        this.pos = pos;
        this.vel = vel;
        this.acc = acc;
        this.mass = mass;
    }

    /*
     * Gets the position Vector2D of the body
     * @return the position Vector2D
     */

    public Vector2D getPos(){
        return pos;
    }

    /*
     * Gets the components of the position of the body in a String
     * @return the position components
     */
    public String getPosComponents(){
        return String.valueOf(pos.getComponents()[0]) + "," + String.valueOf(pos.getComponents()[1]);
    }

    /*
     * Gets the velocity Vector2D of the body
     * @return the velocity Vector2D
     */

    public Vector2D getVel(){
        return vel;
    }

    /*
     * Gets the acceleration Vector2D of the body
     * @return the acceleration Vector2D
     */

    public Vector2D getAcc(){
        return acc;
    }

    /*
     * Gets the mass of the body
     * @return the mass of the body
     */

    public double getMass(){
        return mass;
    }

    /*
     * Sets a new xy position for the body
     * @param x the new x position for the body
     * @param y the new y position for the body
     */

    public void setPos(double x, double y){
        this.pos.set(x, y);
    }

    /*
     * Adds a velocity Vector2D to the body's current velocity
     * @param change the velocity vector that is going to be added
     */

    public void addAcc(Vector2D change){
        acc.add(change);
    }

    /*
     * Calculates where the body will be after a certain amount of time
     * @param timeStep the amount of time to calculate the position for
     */
    public void update(double timeStep){
        this.pos.add(this.vel.getMultiplied(timeStep));
        this.vel.add(this.acc.getMultiplied(timeStep));
        this.acc.setZero();
    }

    /*
     * Draws the body on the current pannel
     * @param g the java graphics object for the current pannel
     * @param WIDTH the width of the current pannel
     * @param HEIGHT the height of the current pannel
     * @param panX the amount of panning in the x axis
     * @param panY the amount of panning in the y axis
     * @param scale the amount of scaling for zooming functionality
     */
    public void draw(Graphics g, int WIDTH, int HEIGHT, int panX, int panY, double scale){
        int x = (int)this.pos.getComponents()[0];
        int y = (int)this.pos.getComponents()[1];
        int red = Math.min((int)vel.getLength()*8,255);
        int blue = Math.max(255 - (int)vel.getLength()*8,0);
        g.setColor(new Color(red,0,blue));
        int radius = Math.max((int)(Math.cbrt((3 * mass) / (4 * Math.PI))/scale),1);
        g.fillOval((int)(x/scale+(WIDTH/2)*(1-1/scale)-(radius/2))+panX,(int)(y/scale+(HEIGHT/2)*(1-1/scale)-(radius/2))+panY,radius, radius);
    }
}
