package ParkingStrategy;

import Entities.ParkingFloor;
import Entities.ParkingSpot;
import Entities.Vehicle;

import java.util.List;
import java.util.UUID;

public interface ParkingStrategy {
    ParkingSpot getParkingSpot(List<ParkingFloor> floors, Vehicle vehicle);
}
