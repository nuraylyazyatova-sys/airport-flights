public class FlightTest {
    public static void main(String[] args) {
        FlightService service = new FlightService();
        check(service.getAll().size() == 4, "рейстер саны");
        check(service.search("алм").size() == 1, "іздеу");
        check(service.findDelayed().size() == 1, "кешіккен рейстер");

        BoardingService boarding = new BoardingService();
        Flight f = service.search("DV 702").get(0);
        var early = f.getDepartureTime().minusMinutes(60);
        var late = f.getDepartureTime().minusMinutes(10);
        check(boarding.canBoard(f, early, true), "екі шарт орындалды");
        check(!boarding.canBoard(f, late, true), "тіркеу кеш");
        check(!boarding.canBoard(f, early, false), "қауіпсіздіктен өтпеген");
                NotificationService notifications = new NotificationService();
        Flight delayed = service.search("KC 961").get(0);
        Flight cancelled = service.search("KC 223").get(0);
        check(notifications.messageFor(delayed).contains("кешіктірілді"), "кешігу хабарламасы");
        check(notifications.messageFor(cancelled).contains("тоқтатылды"), "тоқтату хабарламасы");
        check(notifications.messageFor(f).isEmpty(), "хабарлама қажет емес");
        System.out.println("TEST PASSED");
    }

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("TEST FAILED: " + name);
        }
    }
}