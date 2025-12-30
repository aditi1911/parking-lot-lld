package FeeStrategy;

import Entities.Ticket;
import Entities.VehicleType;

import java.time.Duration;
import java.util.Map;

public class VehicleBasedFeeStrategy implements FeeStrategy{

    public static final Map<VehicleType,Double> HOURLY_RATES = Map.of(
            VehicleType.TWO_WHEELER, 10.0,
            VehicleType.FOUR_WHEELER,20.0,
            VehicleType.SIX_WHEELER,40.0
    );
    @Override
    public double calculateFee(Ticket ticket) {
        long hours = Duration.between(ticket.getExitTime(), ticket.getEntryTime()).toHours()+1;
        VehicleType type = ticket.getSpot().getType();
        return hours* HOURLY_RATES.get(type);
    }
}
