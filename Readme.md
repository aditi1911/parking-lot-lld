# Multi-Level Parking System
## Requirements
- Multilevel
- Should support 2,4,6 wheelers
- Each spot supports a specific type of vehicle
- upon entry, a vehicle should be allocated a spot and a ticket
- upon exit, fee should be calculated

## Entities

- Parking Lot
- Parking FLoor
- Parking Spot
- Vehicle
- VehicleType (E)
- Ticket

## UML Diagram

- Parking Lot
  - List<ParkingFLoors>
  - parkVehicle(vehicle)
  - unparkVehicle(ticket)
  - getAvailableSpot(vehicleType)
- ParkingFloor
  - floorNumber, List<ParkingSpots>
  - parkVehicle(vehicle)
  - unparkVehicle(spotId)
  - getAvailableSpot(vehicleType)
- ParkingSpot

    - SpotId, CurrentVehicle, type 
    - isAvailable()
    - assignVehicle(vehicle)
    - unassignVehicle(ticket)
- Vehicle

    - vehicleNo, type
- Ticket
  
    - ticketId, vehicleNo, spotId, entryTime

