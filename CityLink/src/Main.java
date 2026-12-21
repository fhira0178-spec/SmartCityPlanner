import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner in = new Scanner(System.in);
    static CityGraph city = new CityGraph();

    public static void main(String[] args) {
        try {
            city.load("data/city.txt");
        } catch (FileNotFoundException e) {
            System.out.println("data/city.txt not found.");
            return;
        }
        while (true) {
            System.out.println("\n===== CityLink: Smart City Network Planner =====");
            System.out.println("1. Location Directory\n2. City Map\n3. Network Check");
            System.out.println("4. Fibre Network Planner\n5. Emergency Dispatch");
            System.out.println("6. Fire Station Planner\n0. Exit");
            switch (ask("Choice")) {
                case "1": directoryMenu(); break;
                case "2": mapMenu(); break;
                case "3": networkCheck(); break;
                case "4": fibre(); break;
                case "5": emergency(); break;
                case "6": fireStation(); break;
                case "0": return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    static String ask(String question) {
        System.out.print(question + ": ");
        if (!in.hasNextLine()) System.exit(0);
        return in.nextLine().trim();
    }

    /** Asks for a location name. Returns -1 if it does not exist. */
    static int askLocation(String question) {
        int u = city.directory.get(ask(question));
        if (u == -1) System.out.println("Location not found (names are case sensitive).");
        return u;
    }

    static void directoryMenu() {
        System.out.println("1. Search  2. Add  3. Delete  4. Show hash table");
        switch (ask("Choice")) {
            case "1": {
                int u = askLocation("Name");
                if (u != -1) city.showLocation(u);
                break;
            }
            case "2": {
                String place = ask("New name (use _ instead of space)");
                if (place.isEmpty() || place.contains(" ")) {
                    System.out.println("Invalid name.");
                    return;
                }
                boolean h = ask("Is it a hospital? (y/n)").equalsIgnoreCase("y");
                System.out.println(city.addLocation(place, h) ? "Added."
                        : "Not added (already exists or city is full).");
                break;
            }
            case "3": {
                int u = askLocation("Name");
                if (u != -1) {
                    city.deleteLocation(u);
                    System.out.println("Deleted with all its roads.");
                }
                break;
            }
            case "4": city.directory.display(); break;
            default: System.out.println("Invalid choice.");
        }
    }

    static void mapMenu() {
        System.out.println("1. Display  2. Add road  3. Remove road  4. Summary");
        String choice = ask("Choice");
        if (choice.equals("1")) city.display();
        else if (choice.equals("4")) city.summary();
        else if (choice.equals("2") || choice.equals("3")) {
            int u = askLocation("From");
            if (u == -1) return;
            int v = askLocation("To");
            if (v == -1) return;
            if (choice.equals("3")) {
                System.out.println(city.removeRoad(u, v) ? "Road removed." : "No such road.");
                return;
            }
            try {
                double km = Double.parseDouble(ask("Distance in km"));
                System.out.println(city.addRoad(u, v, km) ? "Road added."
                        : "Not added (road exists, same place, or distance not positive).");
            } catch (NumberFormatException e) {
                System.out.println("Distance must be a number.");
            }
        } else System.out.println("Invalid choice.");
    }

    static void networkCheck() {
        int start = askLocation("Start location for BFS/DFS");
        if (start == -1) return;
        GraphAlgorithms.printOrder(city, "BFS: ",
                GraphAlgorithms.bfs(city, start, new boolean[CityGraph.MAX], new int[CityGraph.MAX]));
        ArrayList<Integer> order = new ArrayList<>();
        GraphAlgorithms.dfs(city, start, new boolean[CityGraph.MAX], order);
        GraphAlgorithms.printOrder(city, "DFS: ", order);
        GraphAlgorithms.checkConnected(city);

        System.out.println("\nFewest roads between two locations");
        int a = askLocation("From");
        if (a == -1) return;
        int b = askLocation("To");
        if (b != -1) GraphAlgorithms.fewestRoads(city, a, b);
    }

    static void fibre() {
        int office = askLocation("Central office location");
        if (office == -1) return;
        GraphAlgorithms.kruskal(city);
        GraphAlgorithms.prim(city, office);
    }

    static void emergency() {
        int place = askLocation("Emergency location");
        if (place == -1) return;
        double before = GraphAlgorithms.dispatch(city, place);
        if (before == GraphAlgorithms.INF || !ask("Close a road? (y/n)").equalsIgnoreCase("y")) return;

        int u = askLocation("Road from");
        if (u == -1) return;
        int v = askLocation("Road to");
        if (v == -1) return;
        double km = city.matrix[u][v];
        if (!city.removeRoad(u, v)) {
            System.out.println("No such road.");
            return;
        }
        System.out.println("New route:");
        double after = GraphAlgorithms.dispatch(city, place);
        if (after != GraphAlgorithms.INF)
            System.out.printf("Longer by %.1f km%n", after - before);
        city.addRoad(u, v, km);   // closure is temporary
    }

    static void fireStation() {
        double[][] d = new double[CityGraph.MAX][CityGraph.MAX];
        int[][] next = new int[CityGraph.MAX][CityGraph.MAX];
        GraphAlgorithms.floyd(city, d, next);
        GraphAlgorithms.printTable(city, d);
        GraphAlgorithms.recommendFireStation(city, d);
        System.out.println("\nShortest path between two locations");
        int a = askLocation("From");
        if (a == -1) return;
        int b = askLocation("To");
        if (b != -1) GraphAlgorithms.printPath(city, d, next, a, b);
    }
}
