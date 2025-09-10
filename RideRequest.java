public class RideRequest implements Comparable<RideRequest> {
    public final User user;
    public final Location destination;
    public final boolean vip;
    public final long timestamp;

    public RideRequest(User user, Location destination, boolean vip) {
        this.user = user;
        this.destination = destination;
        this.vip = vip;
        this.timestamp = System.currentTimeMillis();
    }

    // VIP requests have higher priority, then older requests
    @Override
    public int compareTo(RideRequest other) {
        if (this.vip && !other.vip) return -1;
        if (!this.vip && other.vip) return 1;
        return Long.compare(this.timestamp, other.timestamp);
    }
}