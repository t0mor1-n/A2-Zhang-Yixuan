import java.io.*;
import java.nio.file.*;
import java.util.*;

/**
 * File persistence for the park. One record per line, comma-separated.
 * Loading is tolerant: bad lines are reported and skipped.
 */
public class ParkIO {

    public static void save(Park park, String filename) {
        try (BufferedWriter writer = Files.newBufferedWriter(Path.of(filename))) {
            for (Attraction a : park.getAllAttractions()) {
                writer.write("ATTRACTION," + a.getId() + "," + a.getType() + ","
                        + a.getName() + "," + a.getMaxVisitorsPerCycle());
                writer.newLine();

                Staff op = a.getOperator();
                if (op != null) {
                    writer.write("OPERATOR," + a.getId() + "," + op.getId() + ","
                            + op.getName() + "," + op.getAge() + "," + op.getPosition());
                    writer.newLine();
                }
                for (Visitor v : a.getWaitingLineSnapshot()) {
                    writer.write("WAITING," + a.getId() + "," + v.getId() + ","
                            + v.getName() + "," + v.getAge() + "," + v.getTicketType());
                    writer.newLine();
                }
                for (Visitor v : a.getHistorySnapshot()) {
                    writer.write("HISTORY," + a.getId() + "," + v.getId() + ","
                            + v.getName() + "," + v.getAge() + "," + v.getTicketType());
                    writer.newLine();
                }
            }
            System.out.println("[IO] Park saved to " + filename);
        } catch (IOException e) {
            System.err.println("[IO] Failed to save park: " + e.getMessage());
        }
    }

    public static Park load(String filename) {
        Park park = new Park();
        Path path = Path.of(filename);
        if (!Files.exists(path)) {
            System.err.println("[IO] File not found: " + filename);
            return park;
        }

        List<String> lines = new ArrayList<>();
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line;
            while ((line = reader.readLine()) != null) lines.add(line);
        } catch (IOException e) {
            System.err.println("[IO] Failed to read file: " + e.getMessage());
            return park;
        }

        // Pass 1: create attractions
        for (String line : lines) {
            try {
                String[] parts = line.split(",", -1);
                if (parts.length < 2) { System.err.println("[IO] Skipping short line: " + line); continue; }
                if (!"ATTRACTION".equals(parts[0])) continue;
                if (parts.length != 5) { System.err.println("[IO] Malformed ATTRACTION line: " + line); continue; }
                String id = parts[1], type = parts[2], name = parts[3];
                int max = Integer.parseInt(parts[4]);
                Attraction a = switch (type) {
                    case "Ride" -> new Ride(id, name, max);
                    case "Show" -> new Show(id, name, max);
                    default -> null;
                };
                if (a == null) { System.err.println("[IO] Unknown attraction type: " + type); continue; }
                park.registerAttraction(a);
            } catch (RuntimeException e) {
                System.err.println("[IO] Error in line: " + line + " -> " + e.getMessage());
            }
        }

        // Pass 2: operators, waiting, history
        for (String line : lines) {
            try {
                String[] parts = line.split(",", -1);
                if (parts.length < 2) continue;
                String tag = parts[0];
                if ("ATTRACTION".equals(tag)) continue;
                Attraction a = park.findAttraction(parts[1]);
                if (a == null) { System.err.println("[IO] Unknown attraction id: " + parts[1]); continue; }
                switch (tag) {
                    case "OPERATOR" -> {
                        if (parts.length != 6) { System.err.println("[IO] Malformed OPERATOR: " + line); continue; }
                        a.assignOperator(new Staff(parts[2], parts[3],
                                Integer.parseInt(parts[4]), parts[5]));
                    }
                    case "WAITING" -> {
                        if (parts.length != 6) { System.err.println("[IO] Malformed WAITING: " + line); continue; }
                        a.addToLine(new Visitor(parts[2], parts[3],
                                Integer.parseInt(parts[4]), parts[5]));
                    }
                    case "HISTORY" -> {
                        if (parts.length != 6) { System.err.println("[IO] Malformed HISTORY: " + line); continue; }
                        a.recordInHistory(new Visitor(parts[2], parts[3],
                                Integer.parseInt(parts[4]), parts[5]));
                    }
                    default -> System.err.println("[IO] Unknown tag: " + tag);
                }
            } catch (RuntimeException e) {
                System.err.println("[IO] Error in line: " + line + " -> " + e.getMessage());
            }
        }

        System.out.println("[IO] Park loaded from " + filename);
        return park;
    }
}