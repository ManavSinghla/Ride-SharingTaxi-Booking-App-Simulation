import java.util.*;

public class Main {
    public static void main(String[] args) {
        // Build city map
        CityMap map = new CityMap();
        map.addLocation("A"); map.addLocation("B"); map.addLocation("C"); map.addLocation("D");
        map.addRoad("A", "B"); map.addRoad("B", "C"); map.addRoad("C", "D"); map.addRoad("A", "D");

        // Create users and drivers
        User u1 = new User(1, "Alice", map.getLocation("A"));
        User u2 = new User(2, "Bob", map.getLocation("C"));
        Driver d1 = new Driver(1, "Ryan", map.getLocation("B"));
        Driver d2 = new Driver(2, "Emma", map.getLocation("D"));

        // Ride manager
        RideManager manager = new RideManager(map);
        manager.addDriver(d1); manager.addDriver(d2);

        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Ride-Sharing/Taxi Booking Simulation!");
        System.out.println("Available locations: A, B, C, D");
        System.out.println("Drivers are currently at: ");
        manager.printDrivers();

        while (true) {
            System.out.println("\nMenu:");
            System.out.println("1. Request ride (Alice)");
            System.out.println("2. Request ride (Bob)");
            System.out.println("3. Process next request");
            System.out.println("4. Print drivers");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            int ch = sc.nextInt();

            if (ch == 0) {
                System.out.println("Thank you for using the Ride-Sharing Simulation. Goodbye!");
                break;
            }

            switch (ch) {
                case 1:
                    System.out.println("Alice is at location " + u1.location);
                    System.out.print("Enter Alice's destination (A/B/C/D): ");
                    String destA = sc.next();
                    System.out.print("Is this a VIP request? (y/n): ");
                    boolean vipA = sc.next().equalsIgnoreCase("y");
                    manager.addRequest(new RideRequest(u1, map.getLocation(destA), vipA));
                    System.out.println("Ride request added for Alice from " + u1.location + " to " + destA +
                            (vipA ? " [VIP]" : ""));
                    break;
                case 2:
                    System.out.println("Bob is at location " + u2.location);
                    System.out.print("Enter Bob's destination (A/B/C/D): ");
                    String destB = sc.next();
                    System.out.print("Is this a VIP request? (y/n): ");
                    boolean vipB = sc.next().equalsIgnoreCase("y");
                    manager.addRequest(new RideRequest(u2, map.getLocation(destB), vipB));
                    System.out.println("Ride request added for Bob from " + u2.location + " to " + destB +
                            (vipB ? " [VIP]" : ""));
                    break;
                case 3:
                    System.out.println("Processing the next ride request...");
                    manager.processRequest();
                    break;
                case 4:
                    System.out.println("Current driver statuses:");
                    manager.printDrivers();
                    break;
                default:
                    System.out.println("Invalid choice. Please select a valid option from the menu.");
            }
        }
        sc.close();
    }
}