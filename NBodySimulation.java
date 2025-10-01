import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/*
 * splits simulation tasks across all the avaliable threads of the cpu running the program
 * @author Alexander Locklin
 */
public class NBodySimulation {
    private List<Body> bodies;
    private int numThreads = Runtime.getRuntime().availableProcessors();
    private int numBodies;

    /*
     * creates a new NBodySimulation with a List of bodies
     * @param bodies the list of all bodies
     */
    public NBodySimulation(List<Body> bodies){
        this.bodies = bodies;
        this.numBodies = bodies.size();
    }

    /*
     * adds a body to the list of bodies
     * @param b the body to be added
     */
    public void addBody(Body b){
        bodies.add(b);
        numBodies += 1;
    }

    /*
     * splits the number of bodies equally across all avaliable threads, and allows each thread to calculate those body interactions simultaniously
     * @param timeStep the amount of time in between each calculation
     */
    public void update(double timeStep){
        ExecutorService executor = Executors.newFixedThreadPool(numThreads);
        int chunkSize = numBodies / numThreads;

        for (int i = 0; i < numThreads; i++){
            int start = i * chunkSize;
            int end = (i == numThreads - 1) ? numBodies : start + chunkSize;
            executor.execute(new SimulationTask(bodies, start, end));
        }

        // Update positions after force calculation
        for (Body body : bodies){
            body.update(timeStep);
        }
    }
}
