/**
 * Facility that can be inspected but is not an attraction.
 */
public class Toilet implements Inspectable {
    private final String id;
    private final String location;
    private boolean closed = false;
    private String lastInspectionResult = "N/A";

    public Toilet(String id, String location) {
        this.id = id;
        this.location = location;
    }

    @Override
    public void startInspection() {
        closed = true;
        System.out.println("[Inspection] Toilet " + location + " is now CLOSED for inspection");
    }

    @Override public void recordInspectionResult(String result) { lastInspectionResult = result; }

    @Override
    public void finishInspection() {
        closed = false;
        System.out.println("[Inspection] Toilet " + location + " has REOPENED after inspection");
    }

    @Override public boolean isClosed() { return closed; }
    @Override public String getInspectionTargetName() { return "Toilet " + location; }
    @Override public String getLastInspectionResult() { return lastInspectionResult; }

    @Override
    public String toString() {
        return "Toilet{id=" + id + ", location=" + location + ", closed=" + closed + "}";
    }
}