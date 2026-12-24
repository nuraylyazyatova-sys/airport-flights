public class FlightTest {
    public static void main(String[] args) {
        FlightService service = new FlightService();
        check(service.getAll().size() == 3, "рейстер саны");
        check(service.search("алм").size() == 1, "іздеу");
        check(service.findDelayed().size() == 1, "кешіккен рейстер");

        BoardingService boarding = new BoardingService();
        Flight f = service.search("DV 702").get(0);
        var early = f.getDepartureTime().minusMinutes(60);
        var late = f.getDepartureTime().minusMinutes(10);
        check(boarding.canBoard(f, early, true), "екі шарт орындалды");
        check(!boarding.canBoard(f, late, true), "тіркеу кеш");
        check(!boarding.canBoard(f, early, false), "қауіпсіздіктен өтпеген");
        System.out.println("TEST PASSED");
    }

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("TEST FAILED: " + name);
        }
    }
}