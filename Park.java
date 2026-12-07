import java.util.*;

/**
 * Holds all attractions; supports lookup by ID and park-wide statistics.
 */
public class Park {
    private final Map<String, Attraction> attractions = new HashMap<>();

    public void registerAttraction(Attraction attraction) {
        if (attraction == null) throw new IllegalArgumentException("Attraction must not be null");
        attractions.put(attraction.getId(), attraction);
        System.out.println("[Park] Registered " + attraction);
    }

    public Attraction getAttraction(String id) {
        Attraction a = attractions.get(id);
        if (a == null) System.out.println("[Park] No attraction found with id " + id);
        else           System.out.println("[Park] Found " + a);
        return a;
    }

    /** Silent lookup for IO, so loading does not spam the console. */
    public Attraction findAttraction(String id) { return attractions.get(id); }

    public Collection<Attraction> getAllAttractions() { return attractions.values(); }

    public int getSeatsServed(Attraction attraction) {
        return attraction.getHistoryCount();
    }

    public int getDistinctVisitorCount() {
        Set<Visitor> distinct = new HashSet<>();
        for (Attraction a : attractions.values()) {
            distinct.addAll(a.getHistorySnapshot());
        }
        return distinct.size();
    }

    public void reportAll() {
        System.out.println("[Park] Attraction report:");
        for (Attraction a : attractions.values()) {
            System.out.println("  " + a.getType() + " " + a.getName()
                    + " (id=" + a.getId() + ") seats served=" + getSeatsServed(a));
        }
        System.out.println("[Park] Distinct visitors served: " + getDistinctVisitorCount());
    }
}