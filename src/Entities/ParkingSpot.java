package Entities;

import java.util.Random;
import java.util.UUID;

public class ParkingSpot {
    private final UUID spotId;
    private VehicleType spotType;
    private Vehicle currentVehicle;
    private boolean isAvailable;

    public ParkingSpot(VehicleType type){
        this.spotId = UUID.randomUUID();
        this. spotType = type;
        this.isAvailable = true;
    }

    public UUID getSpotId() {
        return spotId;
    }

    public VehicleType getType() {
        return spotType;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void assignVehicle(Vehicle vehicle){
        if(isAvailable()){
            currentVehicle = vehicle;
            isAvailable = false;
        }else{
            throw new RuntimeException("Spot not available");
        }
    }
    
    public void unassignVehicle(){
        currentVehicle = null;
        isAvailable = true;
    }

    public boolean isSpotFeasible(Vehicle vehicle){
        if(!isAvailable) return false;

        switch (vehicle.getType()){
            case TWO_WHEELER :
                return spotType == VehicleType.TWO_WHEELER;
            case FOUR_WHEELER:
                return spotType == VehicleType.FOUR_WHEELER;
            case SIX_WHEELER:
                return spotType == VehicleType.SIX_WHEELER;
            default:
                return false;
        }
    }
}
