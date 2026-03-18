package Session9;

import java.util.concurrent.locks.ReentrantLock;

public class Intersection {

    private ReentrantLock lock = new ReentrantLock();

    public void arrive(Vehicle v){

        System.out.println(v.getId() + " is approaching");

        while (true){

            if(Simulation.trafficLight.getState() == TrafficLight.State.GREEN
                    || v.getPriority() > 5){

                lock.lock();
                try {
                    System.out.println(v.getId() + " is crossing...");
                    Thread.sleep(1000);
                    System.out.println(v.getId() + " passed!");
                } catch (InterruptedException e){
                    e.printStackTrace();
                } finally {
                    lock.unlock();
                }
                break;
            } else {
                System.out.println(v.getId() + " waiting...");
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
