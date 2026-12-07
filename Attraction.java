import java.util.*;

/**
 * Shared state and behaviour for all attractions.
 * Subclasses decide when a cycle may run.
 */
public abstract class Attraction {
    private final String id;
    private final String name;
    private final int maxVisitorsPerCycle;
    private final Deque<Visitor> waitingLine = new ArrayDeque<>();
    private final List<Visitor> history = new ArrayList<>();
    private Staff operator;
    private int cyclesRun;

    protected Attraction(String id, String name, int maxVisitorsPerCycle) {
        if (id == null || id.isBlank()) throw new IllegalArgumentException("Attraction id required");
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Attraction name required");
        if (maxVisitorsPerCycle <= 0) throw new IllegalArgumentException("maxVisitorsPerCycle must be positive");
        this.id = id;
        this.name = name;
        this.maxVisitorsPerCycle = maxVisitorsPerCycle;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getMaxVisitorsPerCycle() { return maxVisitorsPerCycle; }
    public Staff getOperator() { return operator; }
    public int getCyclesRun() { return cyclesRun; }

    public void assignOperator(Staff staff) {
        if (staff == null) throw new IllegalArgumentException("Staff must not be null");
        this.operator = staff;
        System.out.println("[Attraction] " + name + " operator assigned: " + staff.getName());
    }

    public void removeOperator() {
        if (operator != null) {
            System.out.println("[Attraction] " + name + " operator removed: " + operator.getName());
            operator = null;
        } else {
            System.out.println("[Attraction] " + name + " has no operator to remove");
        }
    }

    // ---------- Part 3: waiting line ----------
    public void addToLine(Visitor visitor) {
        if (visitor == null) throw new IllegalArgumentException("Visitor must not be null");
        waitingLine.offer(visitor);
        System.out.println("[Queue] " + visitor.getName() + " joined line at " + name
                + " (now " + waitingLine.size() + " waiting)");
    }

    public Visitor serveNext() {
        Visitor next = waitingLine.poll();
        if (next == null) {
            System.out.println("[Queue] No visitor waiting at " + name);
        } else {
            System.out.println("[Queue] " + next.getName() + " served next from " + name
                    + " (now " + waitingLine.size() + " waiting)");
        }
        return next;
    }

    public void displayLine() {
        System.out.println("[Queue] Waiting line at " + name + " (" + waitingLine.size() + "):");
        for (Visitor v : waitingLine) {
            System.out.println("  -> " + v);
        }
    }

    protected boolean hasWaitingVisitors() { return !waitingLine.isEmpty(); }

    // ---------- Part 4: visit history ----------
    public void recordInHistory(Visitor visitor) {
        history.add(visitor);
        System.out.println("[History] " + visitor.getName() + " recorded in " + name);
    }

    public boolean hasServed(Visitor visitor) { return history.contains(visitor); }

    public int getHistoryCount() { return history.size(); }

    public void displayHistory() {
        System.out.println("[History] Visit history at " + name + " (" + history.size() + "):");
        for (Visitor v : history) System.out.println("  * " + v);
    }

    public void displayHistorySortedByAge() {
        System.out.println("[History] " + name + " sorted by age:");
        List<Visitor> sorted = new ArrayList<>(history);
        Collections.sort(sorted); // uses Comparable
        for (Visitor v : sorted) System.out.println("  * " + v);
    }

    public void displayHistorySortedByNameThenAge() {
        System.out.println("[History] " + name + " sorted by name then age:");
        List<Visitor> sorted = new ArrayList<>(history);
        sorted.sort(Comparator.comparing(Visitor::getName)
                .thenComparingInt(Visitor::getAge));
        for (Visitor v : sorted) System.out.println("  * " + v);
    }

    // ---------- Part 5: run a cycle ----------
    public abstract int runCycle();

    protected int serveBatch() {
        int toServe = Math.min(maxVisitorsPerCycle, waitingLine.size());
        for (int i = 0; i < toServe; i++) {
            Visitor v = waitingLine.poll();
            if (v != null) {
                history.add(v);
                System.out.println("  [Serve] " + v.getName() + " served at " + name);
            }
        }
        cyclesRun++;
        System.out.println("[Cycle] " + name + " completed cycle #" + cyclesRun
                + " serving " + toServe + " visitor(s)");
        return toServe;
    }

    // ---------- helpers for Park / IO ----------
    public Deque<Visitor> getWaitingLineSnapshot() { return new ArrayDeque<>(waitingLine); }
    public List<Visitor> getHistorySnapshot()     { return new ArrayList<>(history); }

    public abstract String getType();

    @Override
    public String toString() {
        return getType() + "{id=" + id + ", name=" + name
                + ", operator=" + (operator == null ? "none" : operator.getName())
                + ", cycles=" + cyclesRun
                + ", waiting=" + waitingLine.size()
                + ", served=" + history.size() + "}";
    }
}
