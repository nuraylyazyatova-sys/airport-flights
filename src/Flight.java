import java.time.LocalDateTime;

public class Flight {
    private final String number;
    private final String destination;
    private final LocalDateTime departureTime;
    private final FlightStatus status;
    private final int delayMinutes;
    private String terminal = "T1";

    public Flight(String number, String destination, LocalDateTime departureTime,
                  FlightStatus status, int delayMinutes) {
        this.number = number;
        this.destination = destination;
        this.departureTime = departureTime;
        this.status = status;
        this.delayMinutes = delayMinutes;
    }

    public String getNumber() { return number; }
    public String getDestination() { return destination; }
    public LocalDateTime getDepartureTime() { return departureTime; }
    public FlightStatus getStatus() { return status; }
    public int getDelayMinutes() { return delayMinutes; }
    public String getTerminal() { return terminal; }
    public void setTerminal(String terminal) { this.terminal = terminal; }
}