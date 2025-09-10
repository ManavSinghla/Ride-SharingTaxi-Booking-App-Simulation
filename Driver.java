public class Driver {
    public final int id;
    public final String name;
    public Location location;
    public boolean available;
    public Driver(int id, String name, Location location) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.available = true;
    }
}