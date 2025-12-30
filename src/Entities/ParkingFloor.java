package Entities;

import java.util.ArrayList;
import java.util.List;

public class ParkingFloor {
    private final int floorNumber;
    private List<ParkingSpot> parkingSpots = new ArrayList<>();

    public ParkingFloor(int floorNumber){
        this.floorNumber = floorNumber;
    }

    public int getFloorNumber() {
        return floorNumber;
    }

    public List<ParkingSpot> getParkingSpots() {
        return parkingSpots;
    }

    public void addSpot(ParkingSpot spot){
        parkingSpots.add(spot);
    }

    public ParkingSpot getAvailableSpot(Vehicle vehicle){
        for(ParkingSpot spot : parkingSpots){
            if(spot.isAvailable() && spot.getType() == vehicle.getType()){
                return spot;
            }
        }
        return null;
    }
}
