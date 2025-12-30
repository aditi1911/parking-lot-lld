package FeeStrategy;

import Entities.Ticket;

import java.time.Duration;

public class FlatRateFeeStrategy implements FeeStrategy{

    private final static double RATE_PER_HOUR = 10.0;

    @Override
    public double calculateFee(Ticket ticket) {
        long duration = Duration.between(ticket.getExitTime(),ticket.getEntryTime()).toHours();
        return duration * RATE_PER_HOUR;
    }
}
