package ParkingStrategy;

import Entities.ParkingFloor;
import Entities.ParkingSpot;
import Entities.Vehicle;

import java.util.List;
import java.util.UUID;

public class NearestParkingStrategy implements ParkingStrategy{
    @Override
    public ParkingSpot getParkingSpot(List<ParkingFloor> floors, Vehicle vehicle) {
        for(ParkingFloor floor : floors){
            ParkingSpot parkingSpot = floor.getAvailableSpot(vehicle);
            if(parkingSpot != null){
                System.out.println("Floor no:"+floor.getFloorNumber());
                return parkingSpot;
            }
        }
        return null;
    }
}
