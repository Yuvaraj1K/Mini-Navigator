package navigator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Weighted graph implemented using an Adjacency List.
 * Space Complexity: O(V + E)
 */
public class CityGraph {
    private final Map<String, List<Edge>> adjacencyList = new HashMap<>();

    public void addCity(String city) {
        adjacencyList.putIfAbsent(city, new ArrayList<>());
    }

    /**
     * Adds a two-way road between two cities with the given distance in km.
     */
    public void addRoad(String from, String to, int distanceKm) {
        if (distanceKm < 0) {
            throw new IllegalArgumentException("Distance cannot be negative: " + distanceKm);
        }
        addCity(from);
        addCity(to);
        adjacencyList.get(from).add(new Edge(to, distanceKm));
        adjacencyList.get(to).add(new Edge(from, distanceKm));
    }

    public List<Edge> getNeighbors(String city) {
        return adjacencyList.getOrDefault(city, Collections.emptyList());
    }

    public Set<String> getAllCities() {
        return Collections.unmodifiableSet(adjacencyList.keySet());
    }

    public boolean hasCity(String city) {
        return adjacencyList.containsKey(city);
    }

    public void printGraph() {
        System.out.println("=== City Road Network ===");
        for (Map.Entry<String, List<Edge>> entry : adjacencyList.entrySet()) {
            StringBuilder sb = new StringBuilder();
            sb.append(entry.getKey()).append(" -> ");
            List<Edge> edges = entry.getValue();
            for (int i = 0; i < edges.size(); i++) {
                Edge e = edges.get(i);
                sb.append(e.getDestination()).append("(").append(e.getDistanceKm()).append("km)");
                if (i < edges.size() - 1) {
                    sb.append(", ");
                }
            }
            System.out.println(sb);
        }
    }
}
