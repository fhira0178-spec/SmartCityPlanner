import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

/** The city stored as an adjacency list AND an adjacency matrix. */
public class CityGraph {
    static final int MAX = 50;

    static class Edge {
        int to;
        double km;
        Edge(int to, double km) {
            this.to = to;
            this.km = km;
        }
    }

    String[] name = new String[MAX];           // null = empty slot
    boolean[] hospital = new boolean[MAX];
    ArrayList<ArrayList<Edge>> list = new ArrayList<>();
    double[][] matrix = new double[MAX][MAX];  // 0 = no road
    HashTable directory = new HashTable();

    public CityGraph() {
        for (int i = 0; i < MAX; i++) list.add(new ArrayList<>());
    }

    public void load(String path) throws FileNotFoundException {
        try (Scanner in = new Scanner(new File(path))) {
            int locations = in.nextInt(), roads = in.nextInt();
            for (int i = 0; i < locations; i++) {
                String place = in.next();
                addLocation(place, in.next().equals("H"));
            }
            for (int i = 0; i < roads; i++) {
                int u = directory.get(in.next());   // name -> index
                int v = directory.get(in.next());
                double km = Double.parseDouble(in.next());
                if (u == -1 || v == -1 || !addRoad(u, v, km))
                    System.out.println("Skipped invalid road number " + (i + 1));
            }
        }
    }

    public boolean addLocation(String place, boolean isHospital) {
        if (directory.get(place) != -1) return false;
        for (int i = 0; i < MAX; i++) {
            if (name[i] == null) {
                name[i] = place;
                hospital[i] = isHospital;
                directory.put(place, i);
                return true;
            }
        }
        return false;   // city is full
    }

    public void deleteLocation(int u) {
        for (int v = 0; v < MAX; v++) removeRoad(u, v);
        directory.remove(name[u]);
        name[u] = null;
    }

    public boolean addRoad(int u, int v, double km) {
        if (u == v || km <= 0 || matrix[u][v] > 0) return false;
        matrix[u][v] = matrix[v][u] = km;
        list.get(u).add(new Edge(v, km));
        list.get(v).add(new Edge(u, km));
        return true;
    }

    public boolean removeRoad(int u, int v) {
        if (matrix[u][v] == 0) return false;
        matrix[u][v] = matrix[v][u] = 0;
        list.get(u).removeIf(e -> e.to == v);
        list.get(v).removeIf(e -> e.to == u);
        return true;
    }

    public void showLocation(int u) {
        System.out.println(name[u] + " (" + (hospital[u] ? "Hospital" : "Normal") + ")");
        for (Edge e : list.get(u))
            System.out.println("  road to " + name[e.to] + " : " + e.km + " km");
    }

    public void display() {
        System.out.println("\nAdjacency List");
        for (int i = 0; i < MAX; i++) {
            if (name[i] == null) continue;
            System.out.print(name[i] + " ->");
            for (Edge e : list.get(i)) System.out.print(" " + name[e.to] + "(" + e.km + ")");
            System.out.println();
        }
        System.out.println("\nAdjacency Matrix (0 = no road)");
        printHeader();
        for (int i = 0; i < MAX; i++) {
            if (name[i] == null) continue;
            System.out.printf("%2d %-18s", i, name[i]);
            for (int j = 0; j < MAX; j++)
                if (name[j] != null) System.out.printf("%6s", matrix[i][j] == 0 ? "0" : matrix[i][j]);
            System.out.println();
        }
    }

    public void printHeader() {
        System.out.printf("%-21s", "");
        for (int i = 0; i < MAX; i++)
            if (name[i] != null) System.out.printf("%6d", i);
        System.out.println();
    }

    public void summary() {
        int locations = 0, roadEnds = 0, busiest = -1;
        for (int i = 0; i < MAX; i++) {
            if (name[i] == null) continue;
            locations++;
            roadEnds += list.get(i).size();
            if (busiest == -1 || list.get(i).size() > list.get(busiest).size()) busiest = i;
        }
        System.out.println("Locations: " + locations + ", Roads: " + roadEnds / 2);
        if (busiest != -1)
            System.out.println("Busiest junction: " + name[busiest] + " (" + list.get(busiest).size() + " roads)");
    }
}
