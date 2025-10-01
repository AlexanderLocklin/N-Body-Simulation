import java.util.List;

/*
 * a single simulation task that calculates gravitational pulls between objects
 * @author Alexander Locklin
 */
public class SimulationTask implements Runnable{
    private List<Body> bodies;
    private int start;
    private int end;
    private double MIN = 20;

    /*
     * creates the simulation task given the full list of bodies, where to start, and where to end
     * @param bodies the list of all bodies
     * @param start the first body to start calculations
     * @param end the last body to do calculations with
     */
    public SimulationTask(List<Body> bodies, int start, int end){
        this.bodies = bodies;
        this.start = start;
        this.end = end;
    }

    /*
     * starts this method on an avaliable thread, calculates the acceleration of bodies from start to end with all other bodies in the full list
     */
    @Override
    public void run(){
        for (int i = start; i < end; i++) {
            Vector2D p1 = bodies.get(i).getPos();
            double m1 = bodies.get(i).getMass();

            for (int j = i + 1; j < bodies.size(); j++) {
                Vector2D p2 = bodies.get(j).getPos();
                double m2 = bodies.get(j).getMass();

                // calculate the vector difference, calculate the force based on distance, update accelerations
                Vector2D r = p2.getSubtracted(p1);
                double magSq = r.x * r.x + r.y * r.y;
                double mag = Math.sqrt(magSq);
                double clampedMagSq = Math.max(magSq, MIN);
                Vector2D tmp = r.getMultiplied(1.0 / (clampedMagSq * mag));
                bodies.get(i).addAcc(tmp.getMultiplied(m2));
                bodies.get(j).addAcc(tmp.getMultiplied(m1));
            }   
        }
    }
}
