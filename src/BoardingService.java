public class BoardingService {
    public boolean canBoard(Flight flight, boolean securityPassed) {
        return flight.getStatus() == FlightStatus.BOARDING
            && securityPassed;
    }
}