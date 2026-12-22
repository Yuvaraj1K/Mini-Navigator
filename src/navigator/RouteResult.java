package navigator;

import java.util.List;

/**
 * Holds the result of a route lookup (path, total distance, and stop count).
 */
public class RouteResult {
    private final List<String> path;
    private final int totalDistanceKm;

    public RouteResult(List<String> path, int totalDistanceKm) {
        this.path = path;
        this.totalDistanceKm = totalDistanceKm;
    }

    public List<String> getPath() {
        return path;
    }

    public int getTotalDistanceKm() {
        return totalDistanceKm;
    }

    public int getStops() {
        return Math.max(0, path.size() - 1);
    }

    @Override
    public String toString() {
        if (path.isEmpty()) {
            return "No route found.";
        }
        return String.join(" -> ", path)
                + " | Distance: " + totalDistanceKm + " km"
                + " | Hops: " + getStops();
    }
}
