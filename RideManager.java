import java.util.*;

public class RideManager {
    private final List<Driver> drivers = new ArrayList<>();
    private final PriorityQueue<RideRequest> requestQueue = new PriorityQueue<>();
    private final CityMap cityMap;

    public RideManager(CityMap cityMap) {
        this.cityMap = cityMap;
    }

    public void addDriver(Driver d) { drivers.add(d); }
    public void addRequest(RideRequest req) { requestQueue.add(req); }

    // Assign nearest available driver for next ride request
    public void processRequest() {
        if (requestQueue.isEmpty()) {
            System.out.println("No ride requests.");
            return;
        }
        RideRequest req = requestQueue.poll();
        Driver nearest = null;
        int minDist = Integer.MAX_VALUE;
        for (Driver d : drivers) {
            if (d.available) {
                int dist = cityMap.distance(d.location, req.user.location);
                if (dist < minDist) {
                    minDist = dist;
                    nearest = d;
                }
            }
        }
        if (nearest == null) {
            System.out.println("No available drivers for request by " + req.user.name);
        } else {
            nearest.available = false;
            System.out.println("Assigned driver " + nearest.name + " to user " + req.user.name +
                    " [from " + req.user.location + " to " + req.destination + "]");
            // Simulate moving driver to destination (for demo)
            nearest.location = req.destination;
            nearest.available = true; // After ride, driver becomes available
        }
    }

    public void printDrivers() {
        for (Driver d : drivers) {
            System.out.println("Driver " + d.name + " at " + d.location + " [" + (d.available ? "Available" : "Busy") + "]");
        }
    }
}