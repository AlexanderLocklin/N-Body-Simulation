import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List; 

/*
 * program to initialize n-body simulation, jpanel, and key controls
 * @author Alexander Locklin
 */
public class Drawing extends JPanel implements MouseWheelListener, MouseMotionListener, MouseListener, KeyListener{
    // timer for the simulation loop
    Timer simTimer;

    final int FPS = 30;
    final int WIDTH = 850;
    final int HEIGHT = 850;

    private int panX = 0;
    private int panY = 0;
    private int mouseX;
    private int mouseY;
    private boolean toggle;
    private boolean keyToggle;
    private double scale = 1;
    private int numBodies = 6000;
    private List<Body> bodies;
    private NBodySimulation sim;

    /*
     * creates an array list of bodies and fills it with random positions orbiting the centre body
     */
    public void setup(){
        this.bodies = new ArrayList<>();

        for(int i = 0; i < numBodies; i++){
            double x = Math.random() * WIDTH;
            double y = Math.random() * HEIGHT;
            double vx = (Math.random() - 0.5) * 10;
            double vy = (Math.random() - 0.5) * 10;
            Vector2D randV = new Vector2D(vx,vy);
            double mass = 5;
            double scaleV = Math.sqrt(mass/(Math.sqrt((x-WIDTH/2)*(x-WIDTH/2)+(y-HEIGHT/2)*(y-HEIGHT/2))));
            Vector2D newV = new Vector2D(86,0);
            newV.rotateTo(Math.atan2(y-HEIGHT/2,x-WIDTH/2)+Math.PI/2);
            Body b = new Body(new Vector2D(x,y), newV.getAdded(randV).getMultiplied(scaleV), new Vector2D(0,0), mass);
            bodies.add(b);
        }
        // centre body
        bodies.add(new Singularity(new Vector2D(WIDTH/2, HEIGHT/2), new Vector2D(0,0), new Vector2D(0,0), 30000));
        sim = new NBodySimulation(bodies);
    }

    /*
     * draws the frame and each body on the pannel
     * @param g the java graphics object
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2d = (Graphics2D) g;

        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // clear the screen
        g.clearRect(0, 0, WIDTH, HEIGHT);

        // You can add more drawing here
        // black background
        g.setColor(Color.BLACK);
        g.fillRect(0, 0, WIDTH, HEIGHT);
        for(int i = 0; i < bodies.size(); i++){
            this.bodies.get(i).draw(g2d,WIDTH,HEIGHT, panX, panY,scale);
        }
    }

    /*
     * the loop that cycles for every new frame
     */
    public void loop(){
        this.sim.update(0.1);
    }

    /*
     * the method to initialize the jframe and all listeners, as well as begin the simulation
     */
    public Drawing() {
    // Initialize the game window
    JFrame frame = new JFrame("2D N-Body Simulation");
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
    frame.setVisible(true);
    frame.add(this);
    frame.pack();

    this.addMouseWheelListener(this);
    this.addMouseListener(this);
    this.addMouseMotionListener(this);
    frame.addKeyListener(this);


    // call the setup method for parts that need initialized before the game starts
    setup();

    // Initialize game timer to run at a constant FPS
    simTimer = new Timer(1000/FPS, new ActionListener() {
        public void actionPerformed(ActionEvent e) {
            loop();
            repaint();
        }
    });
    simTimer.start();
    }

    /*
     * executed method when running program
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new Drawing();
            }
        });
    }

    // unused
    @Override
    public void mouseClicked(MouseEvent m){
    
    }

    /*
     * method to change the scale based on mouse wheel scrolling
     * @param e the jave MouseWheelEvent object
     */
    @Override
    public void mouseWheelMoved(MouseWheelEvent e) {
        if (e.getPreciseWheelRotation() < 0) {
            scale *= 1.01;
        } else {
            scale /= 1.01;
        }
    }  

    /*
     * method to detect if the mouse is pressed, and calls overlapped method from singularity objects
     * @param e the java MouseEvent object
     */
    @Override
    public void mousePressed(MouseEvent e) {
        for(Body b: bodies){
            if(b instanceof Singularity){
                Singularity s = (Singularity)b;
                if(s.overlapped(e, WIDTH, HEIGHT, panX, panY, scale)){
                    toggle = true;
                }else{
                    toggle = false;
                }
            }
        }
    }

    /*
     * method to detect if the mouse is released, and calls release method from singularity objects
     * @param e the java MouseEvent object
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        for(Body b: bodies){
            if(b instanceof Singularity){
                Singularity s = (Singularity)b;
                s.release();
            }
        }
    }

    // unused
    @Override
    public void mouseEntered(MouseEvent e) {
      
    }

    // unused
    @Override
    public void mouseExited(MouseEvent e) {
        
    }

    /*
     * detects if the mouse is being dragged on the screen and calls drag method from singularity objects
     * @param e the java MouseEvent object
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        for(Body b: bodies){
            if(b instanceof Singularity){
                Singularity s = (Singularity)b;
                s.drag(e, WIDTH, HEIGHT, panX, panY, scale);
            }
        }
    }

    /*
     * gets x and y coordinates of the mouse when moved
     * @param e the java MouseEvent object
     */
    @Override
    public void mouseMoved(MouseEvent e) {
        this.mouseX = e.getX();
        this.mouseY = e.getY();
    }

    // unused
    @Override
    public void keyTyped(KeyEvent e) {
        
    }

    /*
     * pans left and right with arrow keys, centers screen with c, creates singularity with n, continously creates small bodies with m
     * @param e the java KeyEvent object
     */
    @Override
    public void keyPressed(KeyEvent e) {
        
        // left-right
        if(e.getKeyCode() == 37){
            this.panX += 10;
        }else if(e.getKeyCode() == 39){
            this.panX -= 10;
        }

        // up-down
        if(e.getKeyCode() == 38){
            this.panY += 10;
        }else if(e.getKeyCode() == 40){
            this.panY -= 10;
        }

        // center pan (c)
        if(e.getKeyCode() == 67){
            this.panX = 0;
            this.panY = 0;
        }

        // create new singularity (n)
        if(e.getKeyCode() == 78){
            if(!keyToggle){
                double posX = scale*(mouseX-panX-(WIDTH/2)*(1-1/scale));
                double posY = scale*(mouseY-panY-(HEIGHT/2)*(1-1/scale));
                sim.addBody(new Singularity(new Vector2D(posX, posY), new Vector2D(0,0), new Vector2D(0,0), 30000));
                keyToggle = true;
            }
        }

        // spray small planet bodies (m)
        if(e.getKeyCode() == 77){
            double posX = scale*(mouseX-panX-(WIDTH/2)*(1-1/scale)) + (Math.random() * 5);
            double posY = scale*(mouseY-panY-(HEIGHT/2)*(1-1/scale)) + (Math.random() * 5);
            // planet with white colour
            sim.addBody(new Planet(new Vector2D(posX, posY), new Vector2D(0,0), new Vector2D(0,0), 50, 255, 255, 255));
        }
    }

    /*
     * detects when the n key is released so that singularity objects will not be continously created
     * @param e the java KeyEvent object
     */
    @Override
    public void keyReleased(KeyEvent e) {
        if(e.getKeyCode() == 78){
            keyToggle = false;
        }
    }
}