import java.util.ArrayList;
import java.util.Arrays;

/** BFS, DFS, Kruskal, Prim, Dijkstra and Floyd-Warshall. */
public class GraphAlgorithms {
    static final int MAX = CityGraph.MAX;
    static final double INF = Double.POSITIVE_INFINITY;

    // ---------- BFS and DFS ----------

    /** Returns visiting order. parent[] records how each node was reached. */
    static ArrayList<Integer> bfs(CityGraph g, int start, boolean[] visited, int[] parent) {
        ArrayList<Integer> queue = new ArrayList<>();
        queue.add(start);
        visited[start] = true;
        parent[start] = -1;
        for (int front = 0; front < queue.size(); front++) {
            int u = queue.get(front);
            for (CityGraph.Edge e : g.list.get(u)) {
                if (!visited[e.to]) {
                    visited[e.to] = true;
                    parent[e.to] = u;
                    queue.add(e.to);
                }
            }
        }
        return queue;
    }

    static void dfs(CityGraph g, int u, boolean[] visited, ArrayList<Integer> order) {
        visited[u] = true;
        order.add(u);
        for (CityGraph.Edge e : g.list.get(u))
            if (!visited[e.to]) dfs(g, e.to, visited, order);
    }

    static void printOrder(CityGraph g, String title, ArrayList<Integer> order) {
        System.out.print(title);
        for (int i = 0; i < order.size(); i++)
            System.out.print((i == 0 ? "" : " -> ") + g.name[order.get(i)]);
        System.out.println();
    }

    static void checkConnected(CityGraph g) {
        boolean[] visited = new boolean[MAX];
        ArrayList<ArrayList<Integer>> areas = new ArrayList<>();
        for (int i = 0; i < MAX; i++)
            if (g.name[i] != null && !visited[i])
                areas.add(bfs(g, i, visited, new int[MAX]));

        if (areas.size() <= 1) {
            System.out.println("The whole city is connected.");
            return;
        }
        System.out.println("The city is NOT connected. Separate areas: " + areas.size());
        for (int a = 0; a < areas.size(); a++) {
            System.out.print("Area " + (a + 1) + ":");
            for (int u : areas.get(a)) System.out.print(" " + g.name[u]);
            System.out.println();
        }
    }

    static void fewestRoads(CityGraph g, int from, int to) {
        boolean[] visited = new boolean[MAX];
        int[] parent = new int[MAX];
        bfs(g, from, visited, parent);
        if (!visited[to]) {
            System.out.println("No route exists between these locations.");
            return;
        }
        ArrayList<Integer> path = new ArrayList<>();
        for (int u = to; u != -1; u = parent[u]) path.add(0, u);
        printOrder(g, "Route: ", path);
        System.out.println("Roads needed: " + (path.size() - 1));
    }

    // ---------- Minimum Spanning Tree ----------

    static void kruskal(CityGraph g) {
        ArrayList<double[]> roads = new ArrayList<>();   // {u, v, km}
        for (int u = 0; u < MAX; u++)
            for (int v = u + 1; v < MAX; v++)
                if (g.matrix[u][v] > 0) roads.add(new double[] { u, v, g.matrix[u][v] });
        roads.sort((a, b) -> Double.compare(a[2], b[2]));

        DisjointSet set = new DisjointSet(MAX);
        ArrayList<String> chosen = new ArrayList<>();
        double total = 0;
        System.out.println("\n--- Kruskal ---");
        for (double[] r : roads) {
            int u = (int) r[0], v = (int) r[1];
            String road = g.name[u] + " - " + g.name[v] + " (" + r[2] + " km)";
            if (set.union(u, v)) {
                System.out.println("Accepted: " + road + " : joins two separate groups");
                chosen.add(road);
                total += r[2];
            } else {
                System.out.println("Rejected: " + road + " : would form a cycle");
            }
        }
        printCable("Kruskal", chosen, total);
    }

    static void prim(CityGraph g, int office) {
        boolean[] inTree = new boolean[MAX];
        ArrayList<String> chosen = new ArrayList<>();
        double total = 0;
        // Start at the office, then at any unreached area if the city is split.
        for (int i = -1; i < MAX; i++) {
            int start = (i == -1) ? office : i;
            if (g.name[start] == null || inTree[start]) continue;
            MinHeap heap = new MinHeap();
            heap.add(new MinHeap.Item(start, -1, 0));
            while (!heap.isEmpty()) {
                MinHeap.Item item = heap.removeMin();
                int u = item.node;
                if (inTree[u]) continue;
                inTree[u] = true;
                if (item.from != -1) {
                    chosen.add(g.name[item.from] + " - " + g.name[u] + " (" + item.key + " km)");
                    total += item.key;
                }
                for (CityGraph.Edge e : g.list.get(u))
                    if (!inTree[e.to]) heap.add(new MinHeap.Item(e.to, u, e.km));
            }
        }
        printCable("Prim", chosen, total);
    }

    private static void printCable(String title, ArrayList<String> roads, double total) {
        System.out.println("\nRoads selected by " + title + ":");
        for (String r : roads) System.out.println("  " + r);
        System.out.printf("Total cable length: %.1f km%n", total);
    }

    // ---------- Dijkstra ----------

    static double[] dijkstra(CityGraph g, int source, int[] parent) {
        double[] dist = new double[MAX];
        Arrays.fill(dist, INF);
        Arrays.fill(parent, -1);
        dist[source] = 0;
        MinHeap heap = new MinHeap();
        heap.add(new MinHeap.Item(source, -1, 0));
        while (!heap.isEmpty()) {
            MinHeap.Item item = heap.removeMin();
            int u = item.node;
            if (item.key > dist[u]) continue;   // old entry
            for (CityGraph.Edge e : g.list.get(u)) {
                if (dist[u] + e.km < dist[e.to]) {
                    dist[e.to] = dist[u] + e.km;
                    parent[e.to] = u;
                    heap.add(new MinHeap.Item(e.to, u, dist[e.to]));
                }
            }
        }
        return dist;
    }

    /** Prints route from nearest hospital. Returns its length (INF if none). */
    static double dispatch(CityGraph g, int emergency) {
        int[] parent = new int[MAX];
        // Roads are two-way, so one search from the emergency is enough.
        double[] dist = dijkstra(g, emergency, parent);
        int best = -1;
        for (int i = 0; i < MAX; i++)
            if (g.name[i] != null && g.hospital[i] && dist[i] < INF
                    && (best == -1 || dist[i] < dist[best]))
                best = i;
        if (best == -1) {
            System.out.println("No hospital can reach " + g.name[emergency] + ".");
            return INF;
        }
        // parent[] leads from the hospital back to the emergency
        for (int u = best; u != -1; u = parent[u])
            System.out.print(g.name[u] + (parent[u] == -1 ? "" : " -> "));
        System.out.printf(" : %.1f km%n", dist[best]);
        return dist[best];
    }

    // ---------- Floyd-Warshall ----------

    static void floyd(CityGraph g, double[][] d, int[][] next) {
        for (int i = 0; i < MAX; i++)
            for (int j = 0; j < MAX; j++) {
                d[i][j] = (i == j) ? 0 : (g.matrix[i][j] > 0 ? g.matrix[i][j] : INF);
                next[i][j] = j;
            }
        for (int k = 0; k < MAX; k++)
            for (int i = 0; i < MAX; i++)
                for (int j = 0; j < MAX; j++)
                    if (d[i][k] + d[k][j] < d[i][j]) {
                        d[i][j] = d[i][k] + d[k][j];
                        next[i][j] = next[i][k];
                    }
    }

    static void printTable(CityGraph g, double[][] d) {
        System.out.println("\nShortest distances in km (row and column numbers are locations)");
        g.printHeader();
        for (int i = 0; i < MAX; i++) {
            if (g.name[i] == null) continue;
            System.out.printf("%2d %-18s", i, g.name[i]);
            for (int j = 0; j < MAX; j++)
                if (g.name[j] != null)
                    System.out.printf("%6s", d[i][j] == INF ? "INF" : String.format("%.1f", d[i][j]));
            System.out.println();
        }
    }

    static void printPath(CityGraph g, double[][] d, int[][] next, int from, int to) {
        if (d[from][to] == INF) {
            System.out.println("No route exists between these locations.");
            return;
        }
        System.out.print(g.name[from]);
        for (int u = from; u != to; u = next[u][to])
            System.out.print(" -> " + g.name[next[u][to]]);
        System.out.printf(" : %.1f km%n", d[from][to]);
    }

    static void recommendFireStation(CityGraph g, double[][] d) {
        int best = -1;
        double bestFarthest = INF;
        for (int i = 0; i < MAX; i++) {
            if (g.name[i] == null) continue;
            double farthest = 0;
            for (int j = 0; j < MAX; j++)
                if (g.name[j] != null) farthest = Math.max(farthest, d[i][j]);
            if (farthest < bestFarthest) {
                bestFarthest = farthest;
                best = i;
            }
        }
        if (best == -1)
            System.out.println("City is not connected, so one station cannot reach every location.");
        else
            System.out.printf("Best place for fire station: %s (farthest location is %.1f km away)%n",
                    g.name[best], bestFarthest);
    }
}
