/**
 * Show: runs whenever it has an operator, even to an empty house.
 */
public class Show extends Attraction {

    public Show(String id, String name, int maxVisitorsPerCycle) {
        super(id, name, maxVisitorsPerCycle);
    }

    @Override
    public int runCycle() {
        if (getOperator() == null) {
            System.out.println("[Show] " + getName() + " refused: no operator assigned");
            return 0;
        }
        if (!hasWaitingVisitors()) {
            System.out.println("[Show] " + getName() + " performs to an empty house");
        }
        return serveBatch();
    }

    @Override public String getType() { return "Show"; }
}