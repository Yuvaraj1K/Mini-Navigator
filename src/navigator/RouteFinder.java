package navigator;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;

/**
 * Implements core graph routing algorithms:
 * 1) BFS for fewest hops (unweighted shortest path)
 * 2) Dijkstra's algorithm for shortest distance (weighted shortest path)
 */
public class RouteFinder {
    private final CityGraph graph;

    public RouteFinder(CityGraph graph) {
        this.graph = graph;
    }

    /**
     * Breadth-First Search (BFS): finds a route with the fewest stops.
     * Time Complexity: O(V + E)
     * Space Complexity: O(V)
     */
    public RouteResult findFewestHops(String start, String end) {
        if (!graph.hasCity(start) || !graph.hasCity(end)) {
            return new RouteResult(Collections.emptyList(), 0);
        }

        Queue<String> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Map<String, String> parent = new HashMap<>();
        Map<String, Integer> edgeWeightFromParent = new HashMap<>();

        queue.offer(start);
        visited.add(start);

        while (!queue.isEmpty()) {
            String current = queue.poll();
            if (current.equals(end)) {
                return reconstructPath(start, end, parent, edgeWeightFromParent);
            }

            for (Edge edge : graph.getNeighbors(current)) {
                String neighbor = edge.getDestination();
                if (!visited.contains(neighbor)) {
                    visited.add(neighbor);
                    parent.put(neighbor, current);
                    edgeWeightFromParent.put(neighbor, edge.getDistanceKm());
                    queue.offer(neighbor);
                }
            }
        }

        return new RouteResult(Collections.emptyList(), 0);
    }

    /**
     * Dijkstra's Algorithm with Min-Heap (PriorityQueue):
     * finds the route with the smallest total distance.
     * Time Complexity: O((V + E) log V)
     * Space Complexity: O(V)
     */
    public RouteResult findShortestDistance(String start, String end) {
        if (!graph.hasCity(start) || !graph.hasCity(end)) {
            return new RouteResult(Collections.emptyList(), 0);
        }

        Map<String, Integer> distances = new HashMap<>();
        Map<String, String> parent = new HashMap<>();
        Map<String, Integer> edgeWeightFromParent = new HashMap<>();
        PriorityQueue<NodeDistance> minHeap =
                new PriorityQueue<>(Comparator.comparingInt(nd -> nd.distance));

        for (String city : graph.getAllCities()) {
            distances.put(city, Integer.MAX_VALUE);
        }
        distances.put(start, 0);
        minHeap.offer(new NodeDistance(start, 0));

        while (!minHeap.isEmpty()) {
            NodeDistance current = minHeap.poll();

            // Skip outdated entries in the heap
            if (current.distance > distances.get(current.city)) {
                continue;
            }
            if (current.city.equals(end)) {
                return reconstructPath(start, end, parent, edgeWeightFromParent);
            }

            for (Edge edge : graph.getNeighbors(current.city)) {
                String neighbor = edge.getDestination();
                int newDist = current.distance + edge.getDistanceKm();

                if (newDist < distances.get(neighbor)) {
                    distances.put(neighbor, newDist);
                    parent.put(neighbor, current.city);
                    edgeWeightFromParent.put(neighbor, edge.getDistanceKm());
                    minHeap.offer(new NodeDistance(neighbor, newDist));
                }
            }
        }

        return new RouteResult(Collections.emptyList(), 0);
    }

    private RouteResult reconstructPath(
            String start,
            String end,
            Map<String, String> parent,
            Map<String, Integer> edgeWeightFromParent
    ) {
        List<String> path = new ArrayList<>();
        int totalDistance = 0;
        String current = end;

        while (current != null) {
            path.add(current);
            if (current.equals(start)) {
                break;
            }
            totalDistance += edgeWeightFromParent.getOrDefault(current, 0);
            current = parent.get(current);
        }

        Collections.reverse(path);
        return new RouteResult(path, totalDistance);
    }

    private static class NodeDistance {
        final String city;
        final int distance;

        NodeDistance(String city, int distance) {
            this.city = city;
            this.distance = distance;
        }
    }
}
