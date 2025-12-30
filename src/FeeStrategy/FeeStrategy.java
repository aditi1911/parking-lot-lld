package FeeStrategy;

import Entities.Ticket;

public interface FeeStrategy {
    double calculateFee(Ticket ticket);
}
