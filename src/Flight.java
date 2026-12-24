import java.time.ZonedDateTime;

public class Flight {
    private final String number;
    private final String destination;
    private final ZonedDateTime departureTime;
    private final FlightStatus status;
    private final int delayMinutes;

    public Flight(String number, String destination, ZonedDateTime departureTime,
                  FlightStatus status, int delayMinutes) {
        this.number = number;
        this.destination = destination;
        this.departureTime = departureTime;
        this.status = status;
        this.delayMinutes = delayMinutes;
    }

    public String getNumber() { return number; }
    public String getDestination() { return destination; }
    public ZonedDateTime getDepartureTime() { return departureTime; }
    public FlightStatus getStatus() { return status; }
    public int getDelayMinutes() { return delayMinutes; }
}