package navigator;

import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Facade service combining CityGraph, RouteFinder, CityTrie, and LRUCache.
 */
public class NavigationService {
    public enum Algorithm {
        BFS,
        DIJKSTRA
    }

    public static class CachedRouteResponse {
        private final RouteResult result;
        private final boolean cacheHit;
        private final String evictedKey;

        public CachedRouteResponse(RouteResult result, boolean cacheHit, String evictedKey) {
            this.result = result;
            this.cacheHit = cacheHit;
            this.evictedKey = evictedKey;
        }

        public RouteResult getResult() {
            return result;
        }

        public boolean isCacheHit() {
            return cacheHit;
        }

        public String getEvictedKey() {
            return evictedKey;
        }
    }

    private final CityGraph graph;
    private final RouteFinder routeFinder;
    private final CityTrie cityTrie;
    private final LRUCache<String, RouteResult> routeCache;
    private final Map<String, String> normalizedCityMap;

    public NavigationService(CityGraph graph, int cacheCapacity) {
        this.graph = graph;
        this.routeFinder = new RouteFinder(graph);
        this.cityTrie = new CityTrie();
        this.routeCache = new LRUCache<>(cacheCapacity);
        this.normalizedCityMap = new HashMap<>();

        for (String city : graph.getAllCities()) {
            cityTrie.insert(city);
            normalizedCityMap.put(city.toLowerCase(), city);
        }
    }

    public List<String> suggestCities(String prefix, int limit) {
        return cityTrie.suggest(prefix, limit);
    }

    public String resolveCityName(String input) {
        if (input == null) {
            return null;
        }
        return normalizedCityMap.get(input.trim().toLowerCase());
    }

    public CachedRouteResponse findRoute(String startInput, String endInput, Algorithm algorithm) {
        String start = resolveCityName(startInput);
        String end = resolveCityName(endInput);

        if (start == null || end == null) {
            return new CachedRouteResponse(
                    new RouteResult(Collections.emptyList(), 0),
                    false,
                    null
            );
        }

        String cacheKey = buildCacheKey(start, end, algorithm);
        RouteResult cached = routeCache.get(cacheKey);
        if (cached != null) {
            return new CachedRouteResponse(cached, true, null);
        }

        RouteResult computed = (algorithm == Algorithm.BFS)
                ? routeFinder.findFewestHops(start, end)
                : routeFinder.findShortestDistance(start, end);

        String evictedKey = routeCache.put(cacheKey, computed);
        return new CachedRouteResponse(computed, false, evictedKey);
    }

    public List<String> getCacheOrder() {
        return routeCache.getKeysMostRecentFirst();
    }

    public int getCacheCapacity() {
        return routeCache.getCapacity();
    }

    private String buildCacheKey(String start, String end, Algorithm algorithm) {
        return algorithm.name() + ":" + start + "->" + end;
    }
}