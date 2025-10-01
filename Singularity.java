import java.awt.Graphics;
import java.awt.event.MouseEvent;  
import java.awt.image.BufferedImage;
import java.io.File;
import javax.imageio.ImageIO;

/*
 * Represents a singularity in the n-body simulation, a subclass of body
 * @author Alexander Locklin
 */

public class Singularity extends Body{
    private BufferedImage image = null;
    private int XOnScreen;
    private int YOnScreen;
    private boolean toggle;
    private int dimX;
    private int dimY;

    /*
     * creates a new singularity object with all the parameters from body
     * @param pos the position vector of the singularity body
     * @param vel the velocity vector of the singularity body
     * @param acc the acceleration vector of the singularity body
     * @param mass the mass of the singularity body
     * @param dimX the x dimention of the singularity image
     * @param dimY the y dimention of the singularity image
     */
    public Singularity(Vector2D pos, Vector2D vel, Vector2D acc, double mass){
        super(pos, vel, acc, mass);
        toggle = false;
        dimX = 738;
        dimY = 338;
        try{
            this.image = ImageIO.read(new File("singularity.png"));
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    /*
     * returns a boolean based on if the mouse cursor overlaps with the singularity on the screen
     * @param e the java MouseEvent object
     * @param WIDTH the width of the screen
     * @param HEIGHT the height of the screen
     * @param panX the amount of panning in the x axis
     * @param panY the amount of panning in the y axis
     * @param scale the amount of scaling for zooming functionality
     * @return true if mouse overlaps, false otherwise
     */
    public boolean overlapped(MouseEvent e, int WIDTH, int HEIGHT, int panX, int panY, double scale){
        double getX = (e.getX()-(this.dimX/10)/scale);
        double getY = (e.getY()-(this.dimY/10)/scale);
        if(((XOnScreen>getX-50)&&(XOnScreen<getX+50))&&((YOnScreen>getY-35)&&(YOnScreen<getY+35))){
            return true;
        }else{
            return false;
        }
    }

    /*
     * sets the position of the singularity to the mouse location if within x range of +-50 and y range of +-35
     * @param e the java MouseEvent object
     * @param WIDTH the width of the screen
     * @param HEIGHT the height of the screen
     * @param panX the amount of panning in the x axis
     * @param panY the amount of panning in the y axis
     * @param scale the amount of scaling for zooming functionality
     */
    public void drag(MouseEvent e, int WIDTH, int HEIGHT, int panX, int panY, double scale){
        double getX = (e.getX()-(this.dimX/10)/scale);
        double getY = (e.getY()-(this.dimY/10)/scale);
        if(((XOnScreen>getX-50)&&(XOnScreen<getX+50))&&((YOnScreen>getY-35)&&(YOnScreen<getY+35)) || toggle){
            super.setPos(scale*(e.getX()-panX-(WIDTH/2)*(1-1/scale)), scale*(e.getY()-panY-(HEIGHT/2)*(1-1/scale)));
            toggle = true;
        }
    }

    /*
     * sets toggle to false when mouse key is released
     */
    public void release(){
        toggle = false;
    }

    /*
     * Draws the singularity body image on the current pannel 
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
        this.XOnScreen = (int)((x-dimX/10)/scale+(WIDTH/2)*(1-1/scale))+panX;
        this.YOnScreen = (int)((y-dimY/10)/scale+(HEIGHT/2)*(1-1/scale))+panY;
        g.drawImage(this.image,this.XOnScreen, this.YOnScreen, (int)(this.dimX/scale/5), (int)(this.dimY/scale/5),null);
    }
}
