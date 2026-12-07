import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Interactive demo for Assessment 2.
 * A console menu lets the user choose Part 1-8 and enter data.
 */
public class AssignmentTwo {

    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== PROG2004 A2 Interactive Demo =====");
            System.out.println("1. Part 1 - People (input visitors and sort)");
            System.out.println("2. Part 2 - Attractions & Inspection");
            System.out.println("3. Part 3 - Waiting Line (interactive)");
            System.out.println("4. Part 4 - Visit History (interactive)");
            System.out.println("5. Part 5 - Run Attraction (interactive)");
            System.out.println("6. Part 6 - Park Management (interactive)");
            System.out.println("7. Part 7 - Backup / Restore");
            System.out.println("8. Part 8 - Concurrent Running");
            System.out.println("0. Exit");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1": part1(sc); break;
                case "2": part2(sc); break;
                case "3": part3(sc); break;
                case "4": part4(sc); break;
                case "5": part5(sc); break;
                case "6": part6(sc); break;
                case "7": part7(sc); break;
                case "8": part8(sc); break;
                case "0":
                    System.out.println("Bye.");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= Part 1 =================
    static void part1(Scanner sc) {
        System.out.println("\n===== Part 1: Park People =====");

        Staff s1 = new Staff("100", "Alice", 30, "Ride Operator");
        Staff s2 = new Staff("101", "Bob", 25);
        System.out.println(s1);
        System.out.println(s2);

        int n = readInt(sc, "How many visitors to create? (default 4): ", 4);
        if (n < 1) {
            System.out.println("Using default 4.");
            n = 4;
        }

        List<Visitor> visitors = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            System.out.println("--- Visitor " + i + " ---");
            visitors.add(readVisitor(sc, "Visitor " + i));
        }

        System.out.println("Visitors before sorting:");
        for (Visitor v : visitors) System.out.println(v);

        Collections.sort(visitors);
        System.out.println("Visitors sorted by age:");
        for (Visitor v : visitors) System.out.println(v);

        if (!visitors.isEmpty()) {
            Visitor first = visitors.get(0);
            Visitor duplicate = new Visitor(
                    first.getId(), first.getName(), first.getAge(), first.getTicketType());
            System.out.println("Duplicate test: first.equals(duplicate) = "
                    + first.equals(duplicate));
        }
    }

    // ================= Part 2 =================
    static void part2(Scanner sc) {
        System.out.println("\n===== Part 2: Attractions & Inspectable =====");

        Ride ride = new Ride("R1", "Coaster", 3);
        Show show = new Show("S1", "Magic Show", 10);
        Toilet toilet = new Toilet("T1", "Near Entrance");
        Staff staff = new Staff("100", "Alice", 30, "Operator");

        while (true) {
            System.out.println("\n--- Part 2 menu ---");
            System.out.println("1. Show objects");
            System.out.println("2. Assign operator to ride and show");
            System.out.println("3. Remove operator from ride and show");
            System.out.println("4. Staff inspects ride");
            System.out.println("5. Staff inspects toilet");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.println(ride);
                    System.out.println(show);
                    System.out.println(toilet);
                    break;
                case "2":
                    ride.assignOperator(staff);
                    show.assignOperator(staff);
                    break;
                case "3":
                    ride.removeOperator();
                    show.removeOperator();
                    break;
                case "4":
                    staff.performInspection(ride, "PASSED");
                    break;
                case "5":
                    staff.performInspection(toilet, "PASSED");
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= Part 3 =================
    static void part3(Scanner sc) {
        System.out.println("\n===== Part 3: Waiting Line =====");
        Ride ride = new Ride("R1", "Coaster", 2);

        while (true) {
            System.out.println("\n--- Part 3 menu: " + ride.getName() + " ---");
            System.out.println("1. Add visitor to waiting line");
            System.out.println("2. Display waiting line");
            System.out.println("3. Serve next visitor");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    ride.addToLine(readVisitor(sc, "Waiting visitor"));
                    break;
                case "2":
                    ride.displayLine();
                    break;
                case "3":
                    ride.serveNext();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= Part 4 =================
    static void part4(Scanner sc) {
        System.out.println("\n===== Part 4: Visit History =====");
        Ride ride = new Ride("R1", "Coaster", 5);

        while (true) {
            System.out.println("\n--- Part 4 menu: " + ride.getName() + " ---");
            System.out.println("1. Record a visitor in history");
            System.out.println("2. Check whether a visitor is in history");
            System.out.println("3. Show history count");
            System.out.println("4. Display history");
            System.out.println("5. Display history sorted by age");
            System.out.println("6. Display history sorted by name then age");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    ride.recordInHistory(readVisitor(sc, "Served visitor"));
                    break;
                case "2": {
                    Visitor v = readVisitor(sc, "Visitor to check");
                    System.out.println("Contains visitor? " + ride.hasServed(v));
                    break;
                }
                case "3":
                    System.out.println("History count: " + ride.getHistoryCount());
                    break;
                case "4":
                    ride.displayHistory();
                    break;
                case "5":
                    ride.displayHistorySortedByAge();
                    break;
                case "6":
                    ride.displayHistorySortedByNameThenAge();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= Part 5 =================
    static void part5(Scanner sc) {
        System.out.println("\n===== Part 5: Operating an Attraction =====");

        Ride ride = new Ride("R1", "Coaster", 2);
        Show show = new Show("S1", "Magic Show", 3);
        Staff staff = new Staff("100", "Alice", 30);

        while (true) {
            System.out.println("\n--- Part 5 menu ---");
            System.out.println("1. Add visitor to ride queue");
            System.out.println("2. Assign operator to ride");
            System.out.println("3. Run ride cycle");
            System.out.println("4. Close ride for inspection");
            System.out.println("5. Reopen ride after inspection");
            System.out.println("6. Assign operator to show");
            System.out.println("7. Run show cycle (empty house is OK)");
            System.out.println("8. Show status");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    ride.addToLine(readVisitor(sc, "Ride visitor"));
                    break;
                case "2":
                    ride.assignOperator(staff);
                    break;
                case "3":
                    ride.runCycle();
                    break;
                case "4":
                    ride.startInspection();
                    break;
                case "5":
                    ride.finishInspection();
                    break;
                case "6":
                    show.assignOperator(staff);
                    break;
                case "7":
                    show.runCycle();
                    break;
                case "8":
                    System.out.println(ride);
                    System.out.println(show);
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= Part 6 =================
    static void part6(Scanner sc) {
        System.out.println("\n===== Part 6: Managing the Park =====");

        Park park = new Park();
        Ride r1 = new Ride("R1", "Coaster", 3);
        Ride r2 = new Ride("R2", "Ferris Wheel", 4);
        Show s1 = new Show("S1", "Magic Show", 10);
        Staff staff = new Staff("100", "Alice", 30);

        r1.assignOperator(staff);
        r2.assignOperator(staff);
        s1.assignOperator(staff);

        park.registerAttraction(r1);
        park.registerAttraction(r2);
        park.registerAttraction(s1);

        while (true) {
            System.out.println("\n--- Part 6 menu ---");
            System.out.println("1. Look up attraction by ID");
            System.out.println("2. Report all attractions and distinct visitors");
            System.out.println("3. Run R1 cycle");
            System.out.println("4. Run R2 cycle");
            System.out.println("5. Run S1 cycle");
            System.out.println("6. Add visitor to R1 queue");
            System.out.println("7. Add visitor to S1 queue");
            System.out.println("0. Back");
            System.out.print("Choose: ");

            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Attraction ID: ");
                    park.getAttraction(sc.nextLine().trim());
                    break;
                case "2":
                    park.reportAll();
                    break;
                case "3":
                    r1.runCycle();
                    break;
                case "4":
                    r2.runCycle();
                    break;
                case "5":
                    s1.runCycle();
                    break;
                case "6":
                    r1.addToLine(readVisitor(sc, "R1 visitor"));
                    break;
                case "7":
                    s1.addToLine(readVisitor(sc, "S1 visitor"));
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    // ================= Part 7 =================
    static void part7(Scanner sc) throws Exception {
        System.out.println("\n===== Part 7: Backup & Restore =====");

        Park original = new Park();
        Ride r1 = new Ride("R1", "Coaster", 2);
        Show s1 = new Show("S1", "Magic Show", 5);
        Staff op = new Staff("100", "Alice", 30, "Operator");
        r1.assignOperator(op);
        s1.assignOperator(op);

        Visitor v1 = new Visitor("200", "Carol", 25, "Premium");
        Visitor v2 = new Visitor("201", "Dave", 30);
        Visitor v3 = new Visitor("202", "Eve", 20);
        r1.addToLine(v1);
        r1.addToLine(v2);
        r1.recordInHistory(v3);
        s1.addToLine(v3);
        s1.recordInHistory(v1);

        original.registerAttraction(r1);
        original.registerAttraction(s1);

        System.out.print("Backup filename (default park_backup.txt): ");
        String file = sc.nextLine().trim();
        if (file.isEmpty()) file = "park_backup.txt";

        ParkIO.save(original, file);

        System.out.println("--- Restoring ---");
        Park restored = ParkIO.load(file);
        restored.reportAll();

        for (Attraction a : restored.getAllAttractions()) {
            System.out.println("Restored: " + a);
            a.displayLine();
            a.displayHistory();
        }

        System.out.println("--- Missing file test ---");
        ParkIO.load("missing_file.txt");

        System.out.println("--- Corrupted file test ---");
        String badFile = "bad_park.txt";
        try (var w = java.nio.file.Files.newBufferedWriter(
                java.nio.file.Path.of(badFile))) {
            w.write("ATTRACTION,R1,Ride,Good Ride,2\n");
            w.write("THIS IS NOT A VALID LINE\n");
            w.write("ATTRACTION,BAD\n");
            w.write("OPERATOR,R1,100,Alice,30,Operator\n");
            w.write("WAITING,R99,200,Carol,25,Premium\n");
        }
        Park bad = ParkIO.load(badFile);
        bad.reportAll();
    }

    // ================= Part 8 =================
    static void part8(Scanner sc) throws Exception {
        System.out.println("\n===== Part 8: Concurrent Running =====");

        Ride ride = new Ride("R1", "Coaster", 2);
        Show show = new Show("S1", "Magic Show", 3);
        Staff op = new Staff("100", "Alice", 30);
        ride.assignOperator(op);
        show.assignOperator(op);

        int rideQueue = readInt(sc, "Ride queue size (default 6): ", 6);
        int showQueue = readInt(sc, "Show queue size (default 5): ", 5);
        int rideCycles = readInt(sc, "Ride cycles (default 5): ", 5);
        int showCycles = readInt(sc, "Show cycles (default 3): ", 3);

        for (int i = 0; i < rideQueue; i++) {
            ride.addToLine(new Visitor(
                    String.valueOf(200 + i), "RideVisitor" + i, 20 + (i % 10)));
        }
        for (int i = 0; i < showQueue; i++) {
            show.addToLine(new Visitor(
                    String.valueOf(300 + i), "ShowVisitor" + i, 22 + (i % 10)));
        }

        AtomicInteger totalServed = new AtomicInteger(0);
        ExecutorService pool = Executors.newFixedThreadPool(2);
        pool.submit(new AttractionRunner(ride, rideCycles, totalServed));
        pool.submit(new AttractionRunner(show, showCycles, totalServed));
        pool.shutdown();

        boolean finished = pool.awaitTermination(1, TimeUnit.MINUTES);
        if (!finished) System.out.println("[Concurrent] Timed out.");

        System.out.println("[Concurrent] Final park-wide visitors served: "
                + totalServed.get());
        System.out.println(ride);
        System.out.println(show);
    }

    /** Runnable wrapper so an attraction can run on a worker thread. */
    static class AttractionRunner implements Runnable {
        private final Attraction attraction;
        private final int cycles;
        private final AtomicInteger totalServed;

        AttractionRunner(Attraction attraction, int cycles, AtomicInteger totalServed) {
            this.attraction = attraction;
            this.cycles = cycles;
            this.totalServed = totalServed;
        }

        @Override
        public void run() {
            for (int i = 0; i < cycles; i++) {
                int served = attraction.runCycle();
                if (served > 0) totalServed.addAndGet(served);
            }
        }
    }

    // ================= input helpers =================
    static Visitor readVisitor(Scanner sc, String label) {
        while (true) {
            try {
                System.out.print(label + " id (digits only): ");
                String id = sc.nextLine().trim();
                System.out.print(label + " name: ");
                String name = sc.nextLine().trim();
                int age = readInt(sc, label + " age: ", 0);
                System.out.print(label + " ticket (blank = Standard): ");
                String ticket = sc.nextLine().trim();
                if (ticket.isEmpty()) {
                    return new Visitor(id, name, age);
                }
                return new Visitor(id, name, age, ticket);
            } catch (IllegalArgumentException e) {
                System.out.println("Invalid visitor: " + e.getMessage());
                System.out.println("Please try again.");
            }
        }
    }

    static int readInt(Scanner sc, String prompt, int defaultValue) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            if (s.isEmpty()) return defaultValue;
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
}