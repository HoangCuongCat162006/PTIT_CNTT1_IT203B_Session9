package Session9;

public class StandardVehicle extends Vehicle {

    public StandardVehicle(String id, int speed){
        super(id, speed);
    }

    @Override
    public int getPriority(){
        return 1;
    }
}