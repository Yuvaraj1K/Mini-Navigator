# Mini Route Navigator Engine (Stage 1)

A Java-based core routing engine demonstrating practical Data Structures and Algorithms (DSA) using a weighted city road network.

## Stage 1 Features
- **Weighted Graph (`CityGraph.java`)**: Adjacency list representation storing cities and two-way road distances.
- **BFS (`RouteFinder.findFewestHops`)**: Finds the path with the fewest intermediate stops.
- **Dijkstra's Algorithm (`RouteFinder.findShortestDistance`)**: Uses a Min-Heap (`PriorityQueue`) to find the shortest total distance path.
- **Interactive CLI (`Main.java`)**: Runs a built-in demo and lets you query routes between any two cities.

## Complexity Summary
| Algorithm | Time Complexity | Space Complexity | Best For |
| --- | --- | --- | --- |
| Graph (Adjacency List) | `O(1)` add edge | `O(V + E)` | Sparse road networks |
| BFS | `O(V + E)` | `O(V)` | Fewest stops / hops |
| Dijkstra (Min-Heap) | `O((V + E) log V)` | `O(V)` | Shortest distance (non-negative weights) |

## Folder Structure
```text
mini-route-navigator/
├── .vscode/
│   ├── launch.json
│   └── settings.json
├── src/navigator/
│   ├── Edge.java
│   ├── CityGraph.java
│   ├── RouteResult.java
│   ├── RouteFinder.java
│   └── Main.java
└── README.md
```

## How to Run in VS Code
1. Install **JDK 11+** (recommended: Java 17 or 21) and the **Extension Pack for Java** in VS Code.
2. Extract the zip and open the **`mini-route-navigator`** folder in VS Code (**File -> Open Folder**).
3. Press **F5** (or open `Run and Debug` and click **Run Mini Route Navigator**). It launches in the VS Code Integrated Terminal so you can type city names interactively.

## How to Run via Terminal
```bash
cd mini-route-navigator
javac -d out src/navigator/*.java
java -cp out navigator.Main
```

## Planned Next Stages
- **Stage 2:** Trie (city name autocomplete) + Custom LRU Cache (`HashMap` + Doubly Linked List)
- **Stage 3:** Union-Find (DSU) + Kruskal's MST + JUnit 5 unit tests
- **Stage 4:** A* Search heuristic upgrade
