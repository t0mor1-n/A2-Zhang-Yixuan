/**
 * Contract for anything that can be inspected and temporarily closed.
 * Deliberately does not mention attractions, waiting lines or history.
 */
public interface Inspectable {
    void startInspection();
    void recordInspectionResult(String result);
    void finishInspection();
    boolean isClosed();
    String getInspectionTargetName();
    String getLastInspectionResult();
}