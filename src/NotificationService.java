public class NotificationService {
    public String messageFor(Flight flight) {
        if (flight.getStatus() == FlightStatus.DELAYED) {
            return flight.getNumber() + " рейсі " + flight.getDelayMinutes() + " минутқа кешіктірілді";
        }
        if (flight.getStatus() == FlightStatus.CANCELLED) {
            return flight.getNumber() + " рейсі тоқтатылды";
        }
        return "";
    }
}