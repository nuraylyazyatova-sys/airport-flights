import java.time.LocalDateTime;
import java.util.List;

public class FlightService {
    private final List<Flight> flights = List.of(
        new Flight("KC 851", "Алматы", LocalDateTime.of(2026, 12, 25, 8, 30), FlightStatus.SCHEDULED, 0),
        new Flight("DV 702", "Шымкент", LocalDateTime.of(2026, 12, 25, 9, 15), FlightStatus.BOARDING, 0),
        new Flight("KC 961", "Стамбул", LocalDateTime.of(2026, 12, 25, 11, 0), FlightStatus.SCHEDULED, 45)
    );

    public List<Flight> getAll() {
        return flights;
    }
}
