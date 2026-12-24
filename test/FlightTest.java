public class FlightTest {
    public static void main(String[] args) {
        check(new FlightService().getAll().size() == 3, "рейстер саны");
        System.out.println("TEST PASSED");
    }

    private static void check(boolean condition, String name) {
        if (!condition) {
            throw new AssertionError("TEST FAILED: " + name);
        }
    }
}
