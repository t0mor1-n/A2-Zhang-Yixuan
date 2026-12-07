/**
 * A park visitor. Ordered by age; identity is the visitor ID.
 */
public class Visitor extends Person implements Comparable<Visitor> {
    private final String ticketType;

    public Visitor(String id, String name, int age) {
        this(id, name, age, "Standard");
    }

    public Visitor(String id, String name, int age, String ticketType) {
        super(id, name, age);
        this.ticketType = (ticketType == null || ticketType.isBlank())
                ? "Standard" : ticketType;
    }

    public String getTicketType() { return ticketType; }

    @Override
    public int compareTo(Visitor other) {
        return Integer.compare(this.getAge(), other.getAge());
    }

    @Override
    public String toString() {
        return "Visitor{id=" + getId() + ", name=" + getName()
                + ", age=" + getAge() + ", ticket=" + ticketType + "}";
    }
}