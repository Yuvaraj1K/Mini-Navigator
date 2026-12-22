# Mini Route Navigator

A web-based route navigation application that finds and compares routes between cities using **Breadth-First Search (BFS)** and **Dijkstra's Shortest Path Algorithm**.

The application uses Java and Spring Boot for backend route calculations and AngularJS for the frontend interface.

## Project Overview

Mini Route Navigator allows users to select a starting city and destination city and compare two different routing algorithms.

- **BFS:** Finds a route with the fewest number of road connections (hops).
- **Dijkstra:** Finds a route with the minimum total travel distance.

The application displays the calculated route, total distance in kilometres, and number of hops.

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 17 | Backend programming |
| Spring Boot | REST API development |
| Maven | Dependency management and build tool |
| AngularJS 1.8.2 | Frontend application logic |
| HTML5 | Webpage structure |
| CSS3 | User interface styling |
| JavaScript | Frontend functionality |
| Git and GitHub | Version control |

## Project Structure

```text
mini-route-navigator/
│
├── backend/
│   ├── pom.xml
│   └── src/
│       └── main/
│           ├── java/
│           │   └── navigator/
│           │       ├── NavigatorApplication.java
│           │       ├── NavigatorController.java
│           │       ├── CityGraph.java
│           │       ├── Edge.java
│           │       ├── RouteFinder.java
│           │       ├── RouteResult.java
│           │       ├── NavigationService.java
│           │       ├── LRUCache.java
│           │       └── CityTrie.java
│           │
│           └── resources/
│               └── application.properties
│
├── frontend/
│   ├── index.html
│   ├── style.css
│   └── script.js
│
├── README.md
└── .gitignore
```

## Algorithms Implemented

### 1. Breadth-First Search (BFS)

BFS explores the graph level by level to find a path with the fewest road connections.

**Purpose:** Find the route with the minimum number of hops.

### 2. Dijkstra's Algorithm

Dijkstra's algorithm calculates the shortest path in a weighted graph using road distances.

**Purpose:** Find the route with the minimum total distance.

## Sample Network

The application currently uses a sample road network connecting cities in Tamil Nadu.

- Chennai
- Kanchipuram
- Vellore
- Villupuram
- Salem
- Coimbatore
- Trichy
- Thanjavur
- Madurai
- Tirunelveli

## How to Run the Project

### Prerequisites

Install the following:

- Java JDK 17
- Apache Maven
- Visual Studio Code
- A modern web browser
- VS Code Live Server extension

### Step 1: Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/mini-route-navigator.git
```

```bash
cd mini-route-navigator
```

### Step 2: Start the Backend

Navigate to the backend directory:

```bash
cd backend
```

Run the Spring Boot application:

```bash
mvn spring-boot:run
```

The backend starts at:

```text
http://localhost:8080
```

### Step 3: Start the Frontend

1. Open the `frontend` folder in Visual Studio Code.
2. Open `index.html`.
3. Right-click and select **Open with Live Server**.
4. The application will open in your browser.

### Step 4: Find a Route

1. Select a starting city.
2. Select a destination city.
3. Click the **Find Route** button.
4. Compare the BFS and Dijkstra results.

## REST API Endpoints

The Spring Boot backend provides the following endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/cities` | Retrieves available cities |
| GET | `/api/routes?start=Vellore&destination=Trichy` | Calculates and returns BFS and Dijkstra routes |

### Example API Response

```json
{
  "bfs": {
    "path": "Vellore -> Chennai -> Villupuram -> Trichy",
    "distance": 470,
    "hops": 3
  },
  "dijkstra": {
    "path": "Vellore -> Chennai -> Villupuram -> Trichy",
    "distance": 470,
    "hops": 3
  }
}
```

## Application Workflow

1. The user selects the starting city and destination city.
2. AngularJS sends an HTTP request to the Spring Boot backend.
3. The backend receives the request through `NavigatorController`.
4. The `RouteFinder` class executes BFS and Dijkstra algorithms.
5. The backend returns the route results in JSON format.
6. AngularJS displays the results on the webpage.

## Future Improvements

- Add an interactive map with city markers.
- Highlight calculated routes visually.
- Expand the road network with additional cities.
- Add route comparison and improved navigation features.
- Improve the user interface and responsiveness.

## Author

**Your Name**

Mini Route Navigator – A Java and AngularJS-based route navigation project.
