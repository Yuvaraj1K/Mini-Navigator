package navigator;

import java.util.Scanner;

/**
 * Interactive console runner for Mini Route Navigator Engine (Stage 1).
 */
public class Main {
    public static void main(String[] args) {
        CityGraph graph = buildSampleNetwork();
        RouteFinder finder = new RouteFinder(graph);

        graph.printGraph();
        System.out.println();

        // Quick demo showing the difference between BFS (fewest hops) and Dijkstra (shortest distance)
        String demoStart = "Chennai";
        String demoEnd = "Madurai";
        System.out.println("Demo: " + demoStart + " -> " + demoEnd);
        System.out.println("  BFS (Fewest Hops)       : " + finder.findFewestHops(demoStart, demoEnd));
        System.out.println("  Dijkstra (Shortest Dist): " + finder.findShortestDistance(demoStart, demoEnd));
        System.out.println();

        // Interactive menu
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter two cities to compare routes (or type 'exit' to quit).");
            while (true) {
                System.out.print("\nStart city: ");
                String start = scanner.nextLine().trim();
                if (start.equalsIgnoreCase("exit")) {
                    break;
                }
                System.out.print("Destination city: ");
                String end = scanner.nextLine().trim();
                if (end.equalsIgnoreCase("exit")) {
                    break;
                }

                if (!graph.hasCity(start) || !graph.hasCity(end)) {
                    System.out.println("City not found. Available cities: " + graph.getAllCities());
                    continue;
                }

                System.out.println("  BFS (Fewest Hops)       : " + finder.findFewestHops(start, end));
                System.out.println("  Dijkstra (Shortest Dist): " + finder.findShortestDistance(start, end));
            }
        }
    }

    private static CityGraph buildSampleNetwork() {
        CityGraph graph = new CityGraph();

        graph.addRoad("Chennai", "Kanchipuram", 75);
        graph.addRoad("Chennai", "Vellore", 140);
        graph.addRoad("Chennai", "Villupuram", 160);
        graph.addRoad("Kanchipuram", "Vellore", 70);
        graph.addRoad("Vellore", "Salem", 210);
        graph.addRoad("Villupuram", "Trichy", 170);
        graph.addRoad("Villupuram", "Salem", 180);
        graph.addRoad("Salem", "Coimbatore", 170);
        graph.addRoad("Salem", "Madurai", 235);
        graph.addRoad("Trichy", "Madurai", 135);
        graph.addRoad("Trichy", "Thanjavur", 60);
        graph.addRoad("Madurai", "Coimbatore", 215);
        graph.addRoad("Madurai", "Tirunelveli", 160);

        return graph;
    }
}
