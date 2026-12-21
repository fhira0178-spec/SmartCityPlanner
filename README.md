# SmartCityPlanner
# CityLink: Smart City Network Planner

A Java console program that manages a city road network. Locations are nodes and two-way roads (in km) are edges. It uses hashing, BFS, DFS, MST and shortest path algorithms.

## City Graph
```mermaid
graph LR
    City_Hospital ---|2.1| Sector_A
    City_Hospital ---|4.0| University
    City_Hospital ---|1.8| Library
    Sector_A ---|2.8| Sector_B
    Sector_A ---|3.6| University
    Sector_A ---|1.4| Park
    Sector_B ---|1.5| Market
    Sector_B ---|2.3| Sector_C
    Market ---|2.2| University
    Market ---|1.1| Mall
    Market ---|2.6| Bus_Stand
    University ---|1.2| Care_Clinic
    University ---|2.0| Library
    Care_Clinic ---|3.0| Mall
    Sector_C ---|1.6| Children_Hospital
    Sector_C ---|1.9| Bus_Stand
    Children_Hospital ---|2.4| Sector_D
    Sector_D ---|3.5| Airport
    Sector_D ---|1.7| Stadium
    Bus_Stand ---|1.3| Railway_Station
    Bus_Stand ---|2.9| Stadium
    Railway_Station ---|4.2| Airport
    Railway_Station ---|2.5| Mall
    Stadium ---|2.0| Airport
    Park ---|1.9| Sector_B
    Park ---|2.7| Library
    Mall ---|3.8| Stadium
```

## How to Run
1. In Eclipse: File > Import > Existing Projects into Workspace, then select this folder.
2. Open `src/Main.java` and choose Run As > Java Application.

Or from the project folder: `javac -d bin src/*.java` then `java -cp bin Main`.

Location names are case sensitive. Changes made in the menu are not saved to `city.txt`. A road closed in Emergency Dispatch reopens after the new route is shown.

## Output Screenshots
### Module 1: Location Directory
![Module 1]

### Module 2: City Map
![Module 2](screenshots/module2.png)

### Module 3: Network Check
![Module 3](screenshots/module3.png)

### Module 4: Fibre Network Planner
![Module 4](screenshots/module4.png)

### Module 5: Emergency Dispatch
![Module 5](screenshots/module5.png)

### Module 6: Fire Station Planner
![Module 6](screenshots/module6.png)

## Time Complexity
V = locations, E = roads

| Operation | Time |
|---|---|
| Hash search / insert / delete | O(1) average, O(V) worst (insert also finds a free slot, O(V)) |
| BFS, DFS, connected areas, fewest roads | O(V + E) |
| Kruskal (matrix scan, sort, union-find) | O(V² + E log E) |
| Prim (min-heap) | O(E log E) |
| Dijkstra (min-heap) | O(E log E) |
| Floyd-Warshall | O(V³) |

Space: O(V²) for the matrix and O(V + E) for the adjacency list. The arrays have a fixed capacity of 50 locations.
