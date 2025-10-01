import java.awt.Color;
import java.awt.Graphics;

/*
 * Represents a star in the n-body simulation, a subclass of body
 * @auther Alexander Locklin
 */
public class Star extends Body{
    private int red;
    private int green;
    private int blue;
    private int temperature;

    /*
     * creates a new star with all the parameters from body, as well as the temperature of the star in kelvin
     * @param pos the position vector of the star body
     * @param vel the velocity vector of the star body
     * @param acc the acceleration vector of the star body
     * @param mass the mass of the star body
     * @param temperature the temperature of the star body (1000K - 40000K)
     * @param red the red colour value of the star body
     * @param green the green colour value of the star body
     * @param blue the blue colour value of the star body
     */
    public Star(Vector2D pos, Vector2D vel, Vector2D acc, double mass, int temperature){
        super(pos, vel, acc, mass);
        this.temperature = temperature;
    }

    /*
     * sets the temperature of the star and RGB values with conversions (1000K - 40000K)
     * @param temperature the temperature to set the star at
     */

    public void setTemperature(int temperature){
        this.temperature = temperature;

        // red
        if(temperature <= 6600 && temperature > 0){
            this.red = 255;
        }else if(temperature > 6600){
            this.red = (int)(329.698727446*Math.pow(((temperature-6000)/100),-0.1332047592));
        }

        // green
        if(temperature <= 6600 && temperature > 0){
            this.green = (int)(99.4708025861*Math.log10(temperature/100)-161.1195681661);
        }else if(temperature > 6600){
            this.green = (int)(288.1221695283*Math.pow(((temperature-6000)/100),-0.0755148492));
        }

        // blue
        if(temperature <= 1900 && temperature > 0){
            this.blue = 0;
        }else if(1900 < temperature && temperature <= 6600){
            this.blue = (int)(138.5177312231*Math.log10(temperature-1000)-305.0447927307);
        }else if(temperature > 6600){
            this.blue = 255;
        }

        // temperature must be within 1000 or 40000 for the calculations, otherwise the star will just be set to no colour
        if(temperature < 1000 || temperature > 40000){
            this.red = 0;
            this.green = 0;
            this.blue = 0;
        }
    }

    /*
     * returns a string containing RGB values in the RGB order
     * @return the string of RGB values
     */
    public String getRGB(){
        return String.valueOf(red) + "," + String.valueOf(green) + "," + String.valueOf(blue);
    }

    /*
     * Draws the star body on the current pannel with colour based on star temperature in kelvin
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
        this.setTemperature(temperature);
        g.setColor(new Color(red,green,blue));
        int radius = Math.max((int)(Math.cbrt((3 * super.getMass()) / (4 * Math.PI))/scale),1);
        g.fillOval((int)(x/scale+(WIDTH/2)*(1-1/scale)-(radius/2))+panX,(int)(y/scale+(HEIGHT/2)*(1-1/scale)-(radius/2))+panY,radius, radius);
    }
}