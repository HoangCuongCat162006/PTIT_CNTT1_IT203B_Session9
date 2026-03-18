package Session9;


public abstract class Vehicle implements Runnable {

    protected String id;
    protected int speed;

    public Vehicle(String id, int speed){
        this.id = id;
        this.speed = speed;
    }

    public String getId(){
        return id;
    }

    public abstract int getPriority();

    @Override
    public void run(){
        Simulation.intersection.arrive(this);
    }
}