# Mini Route Navigator

A Java and Spring Boot route navigation project that finds and compares paths between cities using **BFS (Fewest Hops)** and **Dijkstra's Algorithm (Shortest Distance)**. Includes both an interactive CLI and a web UI backed by a REST API.

## Screenshots

### Web UI
Side-by-side comparison of BFS and Dijkstra routes using city dropdowns.

![Web UI Screenshot](screenshots/web-ui.jpg)

### CLI Demo
Interactive terminal output comparing routes between cities (e.g., Chennai → Madurai and Vellore → Trichy).

![CLI Demo Screenshot](screenshots/cli-demo.jpg)

## Features

- **Weighted City Graph (`CityGraph.java`):** Adjacency list representation storing cities and two-way road distances.
- **BFS — Fewest Hops (`RouteFinder.java`):** Finds the route with the minimum number of road connections in \(O(V + E)\) time.
- **Dijkstra's Algorithm — Shortest Distance (`RouteFinder.java`):** Uses a Min-Heap (`PriorityQueue`) to find the shortest total distance path in \(O((V + E)\log V)\) time.
- **City Autocomplete (`CityTrie.java`):** Prefix-based city name lookup using a Trie.
- **Route Caching (`LRUCache.java`):** Custom LRU cache for storing repeated route queries.
- **REST API & Web Interface:** Spring Boot 3.5.7 backend (`NavigatorController.java`, `NavigationService.java`) connected to a web UI (`index.html`, `style.css`, `script.js`).
- **Interactive CLI (`Main.java`):** Runs a built-in demo (Chennai → Madurai) and supports interactive city queries.

## Sample Output

### CLI Demo: Chennai → Madurai

**BFS (Fewest Hops)**

```text
Chennai -> Vellore -> Salem -> Madurai
Distance: 585 km | Hops: 3
```

**Dijkstra (Shortest Distance)**

```text
Chennai -> Villupuram -> Trichy -> Madurai
Distance: 465 km | Hops: 3
```

### Interactive CLI Query: Vellore → Trichy

```text
BFS & Dijkstra:
Vellore -> Chennai -> Villupuram -> Trichy
Distance: 470 km | Hops: 3
```

### Web UI: Coimbatore → Kanchipuram

```text
BFS & Dijkstra:
Coimbatore -> Salem -> Vellore -> Kanchipuram
Distance: 450 km | Hops: 3
```

## Tech Stack

| Category | Technologies |
|---|---|
| Backend | Java 17, Spring Boot 3.5.7, Spring Web |
| Build Tool | Apache Maven |
| Frontend | HTML5, CSS3, JavaScript |
| Framework | AngularJS 1.8.2 |
| Graph Representation | Adjacency List |
| Algorithms | BFS, Dijkstra's Algorithm |
| Data Structures | Min-Heap, Trie, LRU Cache |
| Version Control | Git, GitHub |

## Project Structure

```text
Mini-Route-Navigator/
│
├── backend/
│   └── pom.xml
│
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
│
├── src/
│   └── navigator/
│       ├── CityGraph.java
│       ├── CityTrie.java
│       ├── Edge.java
│       ├── LRUCache.java
│       ├── Main.java
│       ├── NavigationService.java
│       ├── NavigatorController.java
│       ├── RouteFinder.java
│       └── RouteResult.java
│
├── screenshots/
│   ├── web-ui.jpg
│   └── cli-demo.jpg
│
└── README.md
```

## How to Run Locally

### Prerequisites

- Java JDK 17
- Apache Maven
- Visual Studio Code
- VS Code Live Server extension

### 1. Run the Backend (Spring Boot)

Navigate to the backend directory:

```bash
cd backend
```

Start the Spring Boot application:

```bash
mvn spring-boot:run
```

The backend runs at:

```text
http://localhost:8080
```

### 2. Run the Web UI

1. Open the `frontend` folder in Visual Studio Code.
2. Open `index.html`.
3. Right-click and select **Open with Live Server**.

The frontend runs at:

```text
http://127.0.0.1:5500/frontend/index.html
```

### 3. Run the CLI Version

From the project root directory:

Compile the Java files:

```bash
javac -d out src/navigator/*.java
```

Run the CLI application:

```bash
java -cp out navigator.Main
```

## Planned Enhancements

- Migrate the frontend to Angular with TypeScript.
- Add unit tests using JUnit 5.
- Implement Union-Find (Disjoint Set Union) and Kruskal's Minimum Spanning Tree algorithm.
- Implement A* search for efficient route finding.

---

**Mini Route Navigator** — Comparing routes through graph algorithms.
