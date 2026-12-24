import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

public class FlightService {
    private static final ZoneId ZONE = ZoneId.of("Asia/Almaty");

    private final List<Flight> flights = List.of(
        new Flight("KC 851", "Алматы", ZonedDateTime.of(2026, 12, 25, 8, 30, 0, 0, ZONE), FlightStatus.SCHEDULED, 0),
        new Flight("DV 702", "Шымкент", ZonedDateTime.of(2026, 12, 25, 9, 15, 0, 0, ZONE), FlightStatus.BOARDING, 0),
        new Flight("KC 961", "Стамбул", ZonedDateTime.of(2026, 12, 25, 11, 0, 0, 0, ZONE), FlightStatus.DELAYED, 45),
        new Flight("KC 223", "Атырау", ZonedDateTime.of(2026, 12, 25, 13, 40, 0, 0, ZONE), FlightStatus.CANCELLED, 0)
    );

    public List<Flight> search(String query) {
        String text = query.trim().toLowerCase();
        return flights.stream()
            .filter(f -> f.getNumber().toLowerCase().contains(text)
                      || f.getDestination().toLowerCase().contains(text))
            .toList();
    }

    public List<Flight> getAll() {
        return flights;
    }

    public List<Flight> findDelayed() {
        return flights.stream()
            .filter(f -> f.getDelayMinutes() > 0)
            .toList();
    }
}