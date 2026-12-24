public class BoardingService {
    public boolean canBoard(Flight flight) {
        return flight.getStatus() == FlightStatus.BOARDING;
    }
}