import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ConfirmationDrill {
    enum Status { CONFIRMED, REJECTED, UNKNOWN }

    record Outcome(String reservationId, Status status) {}

    interface SupplierClient {
        boolean confirm(String reservationId) throws IOException;
    }

    // Preserve input order. Call the supplier once per unique ID.
    // A false response is REJECTED. IOException means UNKNOWN.
    static List<Outcome> confirmAll(List<String> reservationIds, SupplierClient supplier) {
        throw new UnsupportedOperationException("Implement confirmAll");
    }

    public static void main(String[] args) {
        List<String> calls = new ArrayList<>();
        SupplierClient supplier = id -> {
            calls.add(id);
            if (id.equals("R2")) {
                throw new IOException("Response timed out");
            }
            return Map.of("R1", true, "R3", false, "R4", true).get(id);
        };

        check("empty input", List.of(), confirmAll(List.of(), supplier));
        check("no calls for empty input", List.of(), calls);

        var actual = confirmAll(List.of("R1", "R2", "R1", "R3", "R2", "R4"), supplier);
        check("one outcome per ID in input order", List.of(
                new Outcome("R1", Status.CONFIRMED),
                new Outcome("R2", Status.UNKNOWN),
                new Outcome("R1", Status.CONFIRMED),
                new Outcome("R3", Status.REJECTED),
                new Outcome("R2", Status.UNKNOWN),
                new Outcome("R4", Status.CONFIRMED)), actual);
        check("one supplier call per unique ID", List.of("R1", "R2", "R3", "R4"), calls);
        System.out.println("All confirmation drill checks passed.");
    }

    private static void check(String description, Object expected, Object actual) {
        if (!expected.equals(actual)) {
            throw new AssertionError(description + " expected " + expected + ", got " + actual);
        }
    }
}
