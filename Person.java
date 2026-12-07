/**
 * Base class for anyone in the park: staff and visitors.
 * Enforces valid state in the constructor and compares by ID.
 */
public abstract class Person {
    private final String id;
    private final String name;
    private final int age;

    protected Person(String id, String name, int age) {
        if (id == null || !id.matches("\\d+")) {
            throw new IllegalArgumentException("ID must contain digits only");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name must not be blank");
        }
        if (age < 0) {
            throw new IllegalArgumentException("Age must not be negative");
        }
        this.id = id;
        this.name = name;
        this.age = age;
    }

    public String getId()   { return id; }
    public String getName() { return name; }
    public int getAge()     { return age; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return id.equals(person.id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}