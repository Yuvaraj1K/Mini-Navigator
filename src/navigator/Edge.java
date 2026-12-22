package navigator;

/**
 * Represents a directed road from the current city to a destination city.
 */
public class Edge {
    private final String destination;
    private final int distanceKm;

    public Edge(String destination, int distanceKm) {
        this.destination = destination;
        this.distanceKm = distanceKm;
    }

    public String getDestination() {
        return destination;
    }

    public int getDistanceKm() {
        return distanceKm;
    }
}
