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

## Output of Each Module
### Module 1: Location Directory
```text
===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 1
1. Search  2. Add  3. Delete  4. Show hash table
Choice: 1
Name: Market
Market (Normal)
  road to Sector_B : 1.5 km
  road to University : 2.2 km
  road to Mall : 1.1 km
  road to Bus_Stand : 2.6 km

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 1
1. Search  2. Add  3. Delete  4. Show hash table
Choice: 4
Bucket 0:
Bucket 1:
Bucket 2:
Bucket 3: [Sector_A -> 3]
Bucket 4: [Sector_B -> 4]
Bucket 5: [Sector_C -> 5]
Bucket 6: [Sector_D -> 6] [Care_Clinic -> 2]
Bucket 7: [Bus_Stand -> 10]
Bucket 8:
Bucket 9:
Bucket 10:
Bucket 11:
Bucket 12:
Bucket 13:
Bucket 14: [Park -> 13]
Bucket 15: [Mall -> 15] [Children_Hospital -> 1] [City_Hospital -> 0]
Bucket 16: [Stadium -> 12]
Bucket 17: [Railway_Station -> 11]
Bucket 18:
Bucket 19:
Bucket 20:
Bucket 21:
Bucket 22:
Bucket 23: [Airport -> 9] [Market -> 7]
Bucket 24:
Bucket 25:
Bucket 26:
Bucket 27:
Bucket 28: [Library -> 14] [University -> 8]
Bucket 29:
Bucket 30:
Entries: 16, Collisions: 5
Load factor: 0.52

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 0
```

### Module 2: City Map
```text
===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 2
1. Display  2. Add road  3. Remove road  4. Summary
Choice: 1

Adjacency List
City_Hospital -> Sector_A(2.1) University(4.0) Library(1.8)
Children_Hospital -> Sector_C(1.6) Sector_D(2.4)
Care_Clinic -> University(1.2) Mall(3.0)
Sector_A -> City_Hospital(2.1) Sector_B(2.8) University(3.6) Park(1.4)
Sector_B -> Sector_A(2.8) Market(1.5) Sector_C(2.3) Park(1.9)
Sector_C -> Sector_B(2.3) Children_Hospital(1.6) Bus_Stand(1.9)
Sector_D -> Children_Hospital(2.4) Airport(3.5) Stadium(1.7)
Market -> Sector_B(1.5) University(2.2) Mall(1.1) Bus_Stand(2.6)
University -> City_Hospital(4.0) Sector_A(3.6) Market(2.2) Care_Clinic(1.2) Library(2.0)
Airport -> Sector_D(3.5) Railway_Station(4.2) Stadium(2.0)
Bus_Stand -> Market(2.6) Sector_C(1.9) Railway_Station(1.3) Stadium(2.9)
Railway_Station -> Bus_Stand(1.3) Airport(4.2) Mall(2.5)
Stadium -> Sector_D(1.7) Bus_Stand(2.9) Airport(2.0) Mall(3.8)
Park -> Sector_A(1.4) Sector_B(1.9) Library(2.7)
Library -> City_Hospital(1.8) University(2.0) Park(2.7)
Mall -> Market(1.1) Care_Clinic(3.0) Railway_Station(2.5) Stadium(3.8)

Adjacency Matrix (0 = no road)
                          0     1     2     3     4     5     6     7     8     9    10    11    12    13    14    15
 0 City_Hospital          0     0     0   2.1     0     0     0     0   4.0     0     0     0     0     0   1.8     0
 1 Children_Hospital      0     0     0     0     0   1.6   2.4     0     0     0     0     0     0     0     0     0
 2 Care_Clinic            0     0     0     0     0     0     0     0   1.2     0     0     0     0     0     0   3.0
 3 Sector_A             2.1     0     0     0   2.8     0     0     0   3.6     0     0     0     0   1.4     0     0
 4 Sector_B               0     0     0   2.8     0   2.3     0   1.5     0     0     0     0     0   1.9     0     0
 5 Sector_C               0   1.6     0     0   2.3     0     0     0     0     0   1.9     0     0     0     0     0
 6 Sector_D               0   2.4     0     0     0     0     0     0     0   3.5     0     0   1.7     0     0     0
 7 Market                 0     0     0     0   1.5     0     0     0   2.2     0   2.6     0     0     0     0   1.1
 8 University           4.0     0   1.2   3.6     0     0     0   2.2     0     0     0     0     0     0   2.0     0
 9 Airport                0     0     0     0     0     0   3.5     0     0     0     0   4.2   2.0     0     0     0
10 Bus_Stand              0     0     0     0     0   1.9     0   2.6     0     0     0   1.3   2.9     0     0     0
11 Railway_Station        0     0     0     0     0     0     0     0     0   4.2   1.3     0     0     0     0   2.5
12 Stadium                0     0     0     0     0     0   1.7     0     0   2.0   2.9     0     0     0     0   3.8
13 Park                   0     0     0   1.4   1.9     0     0     0     0     0     0     0     0     0   2.7     0
14 Library              1.8     0     0     0     0     0     0     0   2.0     0     0     0     0   2.7     0     0
15 Mall                   0     0   3.0     0     0     0     0   1.1     0     0     0   2.5   3.8     0     0     0

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 2
1. Display  2. Add road  3. Remove road  4. Summary
Choice: 4
Locations: 16, Roads: 27
Busiest junction: University (5 roads)

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 0
```

### Module 3: Network Check
```text
===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 3
Start location for BFS/DFS: City_Hospital
BFS: City_Hospital -> Sector_A -> University -> Library -> Sector_B -> Park -> Market -> Care_Clinic -> Sector_C -> Mall -> Bus_Stand -> Children_Hospital -> Railway_Station -> Stadium -> Sector_D -> Airport
DFS: City_Hospital -> Sector_A -> Sector_B -> Market -> University -> Care_Clinic -> Mall -> Railway_Station -> Bus_Stand -> Sector_C -> Children_Hospital -> Sector_D -> Airport -> Stadium -> Library -> Park
The whole city is connected.

Fewest roads between two locations
From: City_Hospital
To: Airport
Route: City_Hospital -> University -> Market -> Mall -> Railway_Station -> Airport
Roads needed: 5

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 0
```

### Module 4: Fibre Network Planner
```text
===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 4
Central office location: City_Hospital

--- Kruskal ---
Accepted: Market - Mall (1.1 km) : joins two separate groups
Accepted: Care_Clinic - University (1.2 km) : joins two separate groups
Accepted: Bus_Stand - Railway_Station (1.3 km) : joins two separate groups
Accepted: Sector_A - Park (1.4 km) : joins two separate groups
Accepted: Sector_B - Market (1.5 km) : joins two separate groups
Accepted: Children_Hospital - Sector_C (1.6 km) : joins two separate groups
Accepted: Sector_D - Stadium (1.7 km) : joins two separate groups
Accepted: City_Hospital - Library (1.8 km) : joins two separate groups
Accepted: Sector_B - Park (1.9 km) : joins two separate groups
Accepted: Sector_C - Bus_Stand (1.9 km) : joins two separate groups
Accepted: University - Library (2.0 km) : joins two separate groups
Accepted: Airport - Stadium (2.0 km) : joins two separate groups
Accepted: City_Hospital - Sector_A (2.1 km) : joins two separate groups
Rejected: Market - University (2.2 km) : would form a cycle
Accepted: Sector_B - Sector_C (2.3 km) : joins two separate groups
Accepted: Children_Hospital - Sector_D (2.4 km) : joins two separate groups
Rejected: Railway_Station - Mall (2.5 km) : would form a cycle
Rejected: Market - Bus_Stand (2.6 km) : would form a cycle
Rejected: Park - Library (2.7 km) : would form a cycle
Rejected: Sector_A - Sector_B (2.8 km) : would form a cycle
Rejected: Bus_Stand - Stadium (2.9 km) : would form a cycle
Rejected: Care_Clinic - Mall (3.0 km) : would form a cycle
Rejected: Sector_D - Airport (3.5 km) : would form a cycle
Rejected: Sector_A - University (3.6 km) : would form a cycle
Rejected: Stadium - Mall (3.8 km) : would form a cycle
Rejected: City_Hospital - University (4.0 km) : would form a cycle
Rejected: Airport - Railway_Station (4.2 km) : would form a cycle

Roads selected by Kruskal:
  Market - Mall (1.1 km)
  Care_Clinic - University (1.2 km)
  Bus_Stand - Railway_Station (1.3 km)
  Sector_A - Park (1.4 km)
  Sector_B - Market (1.5 km)
  Children_Hospital - Sector_C (1.6 km)
  Sector_D - Stadium (1.7 km)
  City_Hospital - Library (1.8 km)
  Sector_B - Park (1.9 km)
  Sector_C - Bus_Stand (1.9 km)
  University - Library (2.0 km)
  Airport - Stadium (2.0 km)
  City_Hospital - Sector_A (2.1 km)
  Sector_B - Sector_C (2.3 km)
  Children_Hospital - Sector_D (2.4 km)
Total cable length: 26.2 km

Roads selected by Prim:
  City_Hospital - Library (1.8 km)
  Library - University (2.0 km)
  University - Care_Clinic (1.2 km)
  City_Hospital - Sector_A (2.1 km)
  Sector_A - Park (1.4 km)
  Park - Sector_B (1.9 km)
  Sector_B - Market (1.5 km)
  Market - Mall (1.1 km)
  Sector_B - Sector_C (2.3 km)
  Sector_C - Children_Hospital (1.6 km)
  Sector_C - Bus_Stand (1.9 km)
  Bus_Stand - Railway_Station (1.3 km)
  Children_Hospital - Sector_D (2.4 km)
  Sector_D - Stadium (1.7 km)
  Stadium - Airport (2.0 km)
Total cable length: 26.2 km

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 0
```

### Module 5: Emergency Dispatch
```text
===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 5
Emergency location: Airport
Children_Hospital -> Sector_D -> Airport : 5.9 km
Close a road? (y/n): y
Road from: Sector_D
Road to: Airport
New route:
Children_Hospital -> Sector_D -> Stadium -> Airport : 6.1 km
Longer by 0.2 km

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 0
```

### Module 6: Fire Station Planner
```text
===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 6

Shortest distances in km (row and column numbers are locations)
                          0     1     2     3     4     5     6     7     8     9    10    11    12    13    14    15
 0 City_Hospital        0.0   8.8   5.0   2.1   4.9   7.2  11.2   6.0   3.8  12.9   8.6   9.6  10.9   3.5   1.8   7.1
 1 Children_Hospital    8.8   0.0   8.8   6.7   3.9   1.6   2.4   5.4   7.6   5.9   3.5   4.8   4.1   5.8   8.5   6.5
 2 Care_Clinic          5.0   8.8   0.0   4.8   4.9   7.2   8.5   3.4   1.2   8.8   6.0   5.5   6.8   5.9   3.2   3.0
 3 Sector_A             2.1   6.7   4.8   0.0   2.8   5.1   9.1   4.3   3.6  11.2   6.9   7.9   9.2   1.4   3.9   5.4
 4 Sector_B             4.9   3.9   4.9   2.8   0.0   2.3   6.3   1.5   3.7   8.4   4.1   5.1   6.4   1.9   4.6   2.6
 5 Sector_C             7.2   1.6   7.2   5.1   2.3   0.0   4.0   3.8   6.0   6.8   1.9   3.2   4.8   4.2   6.9   4.9
 6 Sector_D            11.2   2.4   8.5   9.1   6.3   4.0   0.0   6.6   8.8   3.5   4.6   5.9   1.7   8.2  10.8   5.5
 7 Market               6.0   5.4   3.4   4.3   1.5   3.8   6.6   0.0   2.2   6.9   2.6   3.6   4.9   3.4   4.2   1.1
 8 University           3.8   7.6   1.2   3.6   3.7   6.0   8.8   2.2   0.0   9.1   4.8   5.8   7.1   4.7   2.0   3.3
 9 Airport             12.9   5.9   8.8  11.2   8.4   6.8   3.5   6.9   9.1   0.0   4.9   4.2   2.0  10.3  11.1   5.8
10 Bus_Stand            8.6   3.5   6.0   6.9   4.1   1.9   4.6   2.6   4.8   4.9   0.0   1.3   2.9   6.0   6.8   3.7
11 Railway_Station      9.6   4.8   5.5   7.9   5.1   3.2   5.9   3.6   5.8   4.2   1.3   0.0   4.2   7.0   7.8   2.5
12 Stadium             10.9   4.1   6.8   9.2   6.4   4.8   1.7   4.9   7.1   2.0   2.9   4.2   0.0   8.3   9.1   3.8
13 Park                 3.5   5.8   5.9   1.4   1.9   4.2   8.2   3.4   4.7  10.3   6.0   7.0   8.3   0.0   2.7   4.5
14 Library              1.8   8.5   3.2   3.9   4.6   6.9  10.8   4.2   2.0  11.1   6.8   7.8   9.1   2.7   0.0   5.3
15 Mall                 7.1   6.5   3.0   5.4   2.6   4.9   5.5   1.1   3.3   5.8   3.7   2.5   3.8   4.5   5.3   0.0
Best place for fire station: Market (farthest location is 6.9 km away)

Shortest path between two locations
From: City_Hospital
To: Airport
City_Hospital -> Library -> University -> Market -> Mall -> Stadium -> Airport : 12.9 km

===== CityLink: Smart City Network Planner =====
1. Location Directory
2. City Map
3. Network Check
4. Fibre Network Planner
5. Emergency Dispatch
6. Fire Station Planner
0. Exit
Choice: 0
```

## Time Complexity

V = number of locations
E = number of roads

- Hashing (search and delete in hash table): O(1) average, O(V) worst
- BFS: O(V + E)
- DFS: O(V + E)
- Kruskal: O(V² + E log E)
- Prim: O(E log E)
- Dijkstra: O(E log E)
- Floyd-Warshall: O(V³)
- Choosing the fire station: O(V²)

Space: O(V²) for the matrix and O(V + E) for the adjacency list. The arrays have a fixed capacity of 50 locations.
