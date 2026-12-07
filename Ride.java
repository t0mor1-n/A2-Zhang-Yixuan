/**
 * Ride: runs only when it has an operator, is open, and has waiting visitors.
 */
public class Ride extends Attraction implements Inspectable {
    private boolean closed = false;
    private String lastInspectionResult = "N/A";

    public Ride(String id, String name, int maxVisitorsPerCycle) {
        super(id, name, maxVisitorsPerCycle);
    }

    @Override
    public int runCycle() {
        if (getOperator() == null) {
            System.out.println("[Ride] " + getName() + " refused: no operator assigned");
            return 0;
        }
        if (closed) {
            System.out.println("[Ride] " + getName() + " refused: closed for inspection");
            return 0;
        }
        if (!hasWaitingVisitors()) {
            System.out.println("[Ride] " + getName() + " refused: no visitors waiting");
            return 0;
        }
        return serveBatch();
    }

    @Override public String getType() { return "Ride"; }

    @Override
    public void startInspection() {
        closed = true;
        System.out.println("[Inspection] " + getName() + " is now CLOSED for inspection");
    }

    @Override public void recordInspectionResult(String result) { lastInspectionResult = result; }

    @Override
    public void finishInspection() {
        closed = false;
        System.out.println("[Inspection] " + getName() + " has REOPENED after inspection");
    }

    @Override public boolean isClosed() { return closed; }
    @Override public String getInspectionTargetName() { return "Ride " + getName(); }
    @Override public String getLastInspectionResult() { return lastInspectionResult; }
}