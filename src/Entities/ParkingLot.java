package Entities;

import FeeStrategy.FeeStrategy;
import FeeStrategy.VehicleBasedFeeStrategy;
import ParkingStrategy.NearestParkingStrategy;
import ParkingStrategy.ParkingStrategy;


import java.util.*;

public class ParkingLot {
    private static  ParkingLot instance;
    private List<ParkingFloor> parkingFloors = new ArrayList<>();
    private ParkingStrategy parkingStrategy;
    private Map<UUID, Ticket> activeTickets;
    private FeeStrategy feeStrategy;

    private ParkingLot(){
        this.feeStrategy = new VehicleBasedFeeStrategy();
        this.activeTickets = new HashMap<>();
        this.parkingStrategy = new NearestParkingStrategy();
    }

    public static ParkingLot getInstance(){
        if(instance == null){
            return new ParkingLot();
        }
        return instance;
    }

    public void setFeeStrategy(FeeStrategy feeStrategy){
        this.feeStrategy = feeStrategy;
    }

    public void setParkingStrategy(ParkingStrategy parkingStrategy){
        this.parkingStrategy = parkingStrategy;
    }

    public Ticket parkVehicle(Vehicle vehicle){
        ParkingSpot spot = parkingStrategy.getParkingSpot(parkingFloors,vehicle);
        spot.assignVehicle(vehicle);
        Ticket ticket = new Ticket(spot);
        activeTickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    public double unparkVehicle(UUID ticketId){
        Ticket ticket = activeTickets.get(ticketId);
        activeTickets.remove(ticket);

        ticket.getSpot().unassignVehicle();
        ticket.setExitTime();
        double ticketFee = feeStrategy.calculateFee(ticket);
        return ticketFee;
    }

    public void addFloor(ParkingFloor floor){
        parkingFloors.add(floor);
    }
}
