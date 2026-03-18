package Session9;

import java.util.Random;

public class VehicleFactory {

    private static Random random = new Random();

    public static Vehicle createVehicle(int id){

        if(random.nextInt(5) == 0){
            return new EmergencyVehicle("Ambulance-" + id, 100);
        }

        return new StandardVehicle("Car-" + id, 60);
    }
}