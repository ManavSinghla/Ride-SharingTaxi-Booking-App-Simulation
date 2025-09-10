public class User {
    public final int id;
    public final String name;
    public Location location;
    public User(int id, String name, Location location) {
        this.id = id;
        this.name = name;
        this.location = location;
    }
}