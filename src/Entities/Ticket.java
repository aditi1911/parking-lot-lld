package Entities;

import java.time.LocalDateTime;
import java.util.UUID;

public class Ticket {
    private final UUID ticketId;
    private LocalDateTime entryTime;
    private ParkingSpot spot;
    private LocalDateTime exitTime;

    public LocalDateTime getExitTime() {
        return exitTime;
    }

    public Ticket(ParkingSpot spot){
        this.ticketId = UUID.randomUUID();
        this.entryTime = LocalDateTime.now();
        this.spot= spot;
    }

    public UUID getTicketId() {
        return ticketId;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public ParkingSpot getSpot() {
        return spot;
    }

    public void setExitTime(){
        this.exitTime = LocalDateTime.now();
    }
}
