
package navigator;

import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class NavigatorController {

    private final CityGraph graph;
    private final RouteFinder finder;

    public NavigatorController() {
        this.graph = buildSampleNetwork();
        this.finder = new RouteFinder(graph);
    }

    @GetMapping("/cities")
    public List<String> getCities() {
        return new ArrayList<>(graph.getAllCities());
    }

    @GetMapping("/routes")
    public Map<String, Object> findRoutes(
            @RequestParam String start,
            @RequestParam String destination) {

        Map<String, Object> response = new HashMap<>();

        RouteResult bfs =
            finder.findFewestHops(start, destination);

        RouteResult dijkstra =
            finder.findShortestDistance(start, destination);

        response.put("bfs", convertResult(bfs));
        response.put("dijkstra", convertResult(dijkstra));

        return response;
    }

    private Map<String, Object> convertResult(RouteResult result) {

        Map<String, Object> data = new HashMap<>();

        data.put("path", String.join(" -> ", result.getPath()));
        data.put("distance", result.getTotalDistanceKm());
        data.put("hops", result.getStops());

        return data;
    }

    private CityGraph buildSampleNetwork() {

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
