import java.util.*;

public class CityMap {
    // Adjacency list for graph
    private final Map<Location, List<Location>> adj = new HashMap<>();
    private final Map<String, Location> locationMap = new HashMap<>();

    public Location addLocation(String name) {
        Location loc = new Location(name);
        adj.put(loc, new ArrayList<>());
        locationMap.put(name, loc);
        return loc;
    }
    public void addRoad(String from, String to) {
        Location f = locationMap.get(from), t = locationMap.get(to);
        if (f != null && t != null) {
            adj.get(f).add(t);
            adj.get(t).add(f); // Undirected
        }
    }
    public Location getLocation(String name) {
        return locationMap.get(name);
    }

    // BFS for shortest path (returns number of hops)
    public int distance(Location from, Location to) {
        if (from == null || to == null) return Integer.MAX_VALUE;
        Set<Location> visited = new HashSet<>();
        Queue<Location> queue = new LinkedList<>();
        Map<Location, Integer> dist = new HashMap<>();
        queue.add(from); dist.put(from, 0);
        while (!queue.isEmpty()) {
            Location curr = queue.poll();
            if (curr.equals(to)) return dist.get(curr);
            for (Location neighbor : adj.get(curr)) {
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    queue.add(neighbor);
                    dist.put(neighbor, dist.get(curr) + 1);
                }
            }
        }
        return Integer.MAX_VALUE;
    }
}