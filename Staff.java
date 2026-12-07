/**
 * A staff member who can operate attractions and perform inspections.
 */
public class Staff extends Person {
    private final String position;

    public Staff(String id, String name, int age) {
        this(id, name, age, "Attendant");
    }

    public Staff(String id, String name, int age, String position) {
        super(id, name, age);
        this.position = (position == null || position.isBlank())
                ? "Attendant" : position;
    }

    public String getPosition() { return position; }

    public void performInspection(Inspectable target) {
        performInspection(target, "PASSED");
    }

    public void performInspection(Inspectable target, String result) {
        System.out.println("[Staff] " + getName()
                + " begins inspection of " + target.getInspectionTargetName());
        target.startInspection();
        System.out.println("  Closed during inspection: " + target.isClosed());
        target.recordInspectionResult(result);
        System.out.println("  Recorded result: " + result);
        target.finishInspection();
        System.out.println("  Closed after inspection: " + target.isClosed());
    }

    @Override
    public String toString() {
        return "Staff{id=" + getId() + ", name=" + getName()
                + ", age=" + getAge() + ", position=" + position + "}";
    }
}