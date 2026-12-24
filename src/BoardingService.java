import java.time.ZonedDateTime;

public class BoardingService {
    public boolean canBoard(Flight flight, ZonedDateTime checkInTime, boolean securityPassed) {
        return flight.getStatus() == FlightStatus.BOARDING
            && !checkInTime.isAfter(flight.getDepartureTime().minusMinutes(40))
            && securityPassed;
    }
}