package Entities;

public class Vehicle {
    private final String vehicleNo;
    private VehicleType type;

    public Vehicle(String vehicleNo, VehicleType type){
        this.vehicleNo = vehicleNo;
        this.type = type;
    }

    public String getVehicleNo() {
        return vehicleNo;
    }

    public VehicleType getType() {
        return type;
    }
}
