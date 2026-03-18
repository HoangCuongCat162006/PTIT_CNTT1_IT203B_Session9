package Session9;



import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Simulation {

    public static TrafficLight trafficLight = new TrafficLight();
    public static Intersection intersection = new Intersection();

    public static void start(){

        Thread lightThread = new Thread(trafficLight);
        lightThread.setDaemon(true);
        lightThread.start();

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for(int i = 1; i <= 20; i++){
            Vehicle v = VehicleFactory.createVehicle(i);
            executor.submit(v);

            try {
                Thread.sleep(500);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }

        executor.shutdown();
    }
}
