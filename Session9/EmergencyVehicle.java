package Session9;

public class EmergencyVehicle extends Vehicle {

    public EmergencyVehicle(String id, int speed){
        super(id, speed);
    }

    @Override
    public int getPriority(){
        return 10;
    }
}