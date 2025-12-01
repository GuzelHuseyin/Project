package TermProject1;

public class Main {

    static String[] cities = {
            "Istanbul", "Ankara", "Izmir", "Bursa",
            "Adana", "Gaziantep", "Konya", "Diyarbakir"
    };

    static int[][] matrix = {
            {0,449,99999,153,99999,99999,645,99999},
            {449,0,591,389,484,705,266,1003},
            {99999,591,0,333,898,1118,560,99999},
            {153,389,333,0,856,1075,507,99999},
            {99999,484,898,856,0,225,346,525},
            {99999,705,1118,1075,225,0,568,315},
            {645,266,560,507,346,568,0,866},
            {99999,1003,99999,99999,525,315,866,0}
    };

    public static void main(String[] args) {

        Graph graph = new Graph();

        // ŞEHİRLERİ EKLE
        NodeCity[] cityObjects = new NodeCity[cities.length];
        for (int i = 0; i < cities.length; i++) {
            cityObjects[i] = new NodeCity(cities[i]);
            graph.addNode(cityObjects[i]);
        }

        // MATRİSTEN KENAR EKLE
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if (matrix[i][j] != 0 && matrix[i][j] != 99999) {
                    graph.addEdge(cityObjects[i], cityObjects[j], matrix[i][j]);
                }
            }
        }

        int start = 0; // İstanbul
        int dest = 7;  // Diyarbakır

        System.out.println("--------------------------------------------------");
        System.out.println("Calculating paths: " + cities[start] + " → " + cities[dest]);
        System.out.println("--------------------------------------------------\n");

        // ---------------- DFS ----------------
        long t1 = System.nanoTime();
        var dfsPath = graph.DFS(start, dest);
        long t2 = System.nanoTime();

        System.out.println("DFS Complexity: O(V + E)");
        System.out.println("DFS Path: ");
        print(dfsPath);
        System.out.println("DFS Distance: " + distance(graph, dfsPath));
        System.out.println("DFS Runtime (ns): " + (t2 - t1));
        System.out.println();

        // ---------------- DFS-SHORTEST ----------------
        long t3 = System.nanoTime();
        var dfsShort = graph.DFS_Shortest(start, dest);
        long t4 = System.nanoTime();

        System.out.println("DFS-Shortest Complexity: O(V!)");
        System.out.println("DFS-Shortest Path: ");
        print(dfsShort);
        System.out.println("DFS-Shortest Distance: " + distance(graph, dfsShort));
        System.out.println("DFS-Shortest Runtime (ns): " + (t4 - t3));
        System.out.println();

        // ---------------- DIJKSTRA ----------------
        long t5 = System.nanoTime();
        var dijkstra = graph.dijkstra(start, dest);
        long t6 = System.nanoTime();

        System.out.println("Dijkstra Complexity: O((V + E) log V)");
        System.out.println("Dijkstra Path: ");
        print(dijkstra);
        System.out.println("Dijkstra Distance: " + distance(graph, dijkstra));
        System.out.println("Dijkstra Runtime (ns): " + (t6 - t5));
        System.out.println();

        // Ek bilgi:
        System.out.println("NOTE:");
        System.out.println("Path print complexity: O(V)");
        System.out.println("Distance calculation complexity: O(E)");
    }

    // PATH YAZDIRMA — O(V)
    static void print(CustomLinkedList<NodeCity> path) {
        for (int i = 0; i < path.size(); i++) {
            System.out.print(path.get(i).name);
            if (i != path.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
    }

    // MESAFE HESAPLAMA — O(E)
    static int distance(Graph g, CustomLinkedList<NodeCity> path) {
        int total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            int idx = g.findIndex(path.get(i));
            CustomLinkedList<Edge> edges = g.adjList.get(idx);

            for (int j = 0; j < edges.size(); j++) {
                if (edges.get(j).destination.name.equals(path.get(i + 1).name)) {
                    total += edges.get(j).weight;
                }
            }
        }
        return total;
    }
}



