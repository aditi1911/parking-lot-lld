import Entities.*;
import FeeStrategy.VehicleBasedFeeStrategy;
import ParkingStrategy.NearestParkingStrategy;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = ParkingLot.getInstance();

        //1st floor
        ParkingFloor floor1 = new ParkingFloor(1);
        floor1.addSpot(new ParkingSpot(VehicleType.TWO_WHEELER));
        floor1.addSpot(new ParkingSpot(VehicleType.TWO_WHEELER));
        floor1.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));
        floor1.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));
        floor1.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));

        parkingLot.addFloor(floor1);

        ParkingFloor floor2 = new ParkingFloor(2);
        floor2.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));
        floor2.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));
        floor2.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));
        floor2.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));
        floor2.addSpot(new ParkingSpot(VehicleType.FOUR_WHEELER));

        parkingLot.addFloor(floor2);

        ParkingFloor floor3 = new ParkingFloor(3);
        floor3.addSpot(new ParkingSpot(VehicleType.TWO_WHEELER));
        floor3.addSpot(new ParkingSpot(VehicleType.TWO_WHEELER));
        floor3.addSpot(new ParkingSpot(VehicleType.SIX_WHEELER));
        floor3.addSpot(new ParkingSpot(VehicleType.SIX_WHEELER));
        floor3.addSpot(new ParkingSpot(VehicleType.SIX_WHEELER));

        parkingLot.addFloor(floor3);


        parkingLot.setParkingStrategy(new NearestParkingStrategy());
        parkingLot.setFeeStrategy(new VehicleBasedFeeStrategy());

        //============================================================//


        Vehicle bike = new Vehicle("UP77BQ7989", VehicleType.TWO_WHEELER);
        Vehicle scooty = new Vehicle("UP78BQ7989", VehicleType.TWO_WHEELER);
        Vehicle car = new Vehicle("UP32BQ7989", VehicleType.FOUR_WHEELER);
        Vehicle car2 = new Vehicle("UP32BQ7989", VehicleType.FOUR_WHEELER);
        Vehicle car3 = new Vehicle("UP32BQ7989", VehicleType.FOUR_WHEELER);
        Vehicle car4 = new Vehicle("UP32BQ7989", VehicleType.FOUR_WHEELER);
        Vehicle truck = new Vehicle("UP16BQ7989", VehicleType.SIX_WHEELER);

        Ticket bikeTicket = parkingLot.parkVehicle(bike);
        Ticket scootyTicket = parkingLot.parkVehicle(scooty);
        Ticket carTicket = parkingLot.parkVehicle(car);
        Ticket car2Ticket = parkingLot.parkVehicle(car2);
        Ticket car3Ticket = parkingLot.parkVehicle(car3);
        Ticket car4Ticket = parkingLot.parkVehicle(car4);
        Ticket truckTicket = parkingLot.parkVehicle(truck);

        double truckFee = parkingLot.unparkVehicle(truckTicket.getTicketId());
        System.out.println("Parking fee: "+truckFee);


    }
}