package TermProject1;

import java.util.PriorityQueue;
import java.util.Comparator;

public class Graph {

    CustomLinkedList<NodeCity> cityNames = new CustomLinkedList<>();
    CustomLinkedList<CustomLinkedList<Edge>> adjList = new CustomLinkedList<>();

    // -------------------------
    // ŞEHİR EKLEME
    // -------------------------
    public void addNode(NodeCity city) {
        cityNames.add(city);
        adjList.add(new CustomLinkedList<>());
    }

    // -------------------------
    // KENAR EKLEME (YOL VARSA)
    // -------------------------
    public void addEdge(NodeCity source, NodeCity destination, int weight) {
        int index = findIndex(source);
        if (index != -1) {
            adjList.get(index).add(new Edge(destination, weight));
        }
    }

    // -------------------------
    // ŞEHİR İNDEKSİ BUL
    // -------------------------
    public int findIndex(NodeCity city) {
        for (int i = 0; i < cityNames.size(); i++) {
            if (cityNames.get(i).name.equals(city.name)) return i;
        }
        return -1;
    }

    // -------------------------
    // DFS ALGORİTMASI
    // -------------------------
    public CustomLinkedList<NodeCity> DFS(int start, int destination) {

        boolean[] visited = new boolean[cityNames.size()];
        int[] parent = new int[cityNames.size()];
        CustomStack<Integer> stack = new CustomStack<>();

        for (int i = 0; i < parent.length; i++) parent[i] = -1;

        stack.push(start);
        visited[start] = true;

        while (!stack.isEmpty()) {
            int current = stack.pop();
            if (current == destination) break;

            CustomLinkedList<Edge> edges = adjList.get(current);

            for (int i = 0; i < edges.size(); i++) {
                NodeCity next = edges.get(i).destination;
                int nextIndex = findIndex(next);

                if (!visited[nextIndex]) {
                    visited[nextIndex] = true;
                    parent[nextIndex] = current;
                    stack.push(nextIndex);
                }
            }
        }

        return buildPath(parent, start, destination);
    }

    // -------------------------
    // DFS SHORTEST (TÜM YOLLARI DENE)
    // -------------------------
    public CustomLinkedList<NodeCity> DFS_Shortest(int start, int destination) {

        boolean[] visited = new boolean[cityNames.size()];
        CustomLinkedList<NodeCity> currentPath = new CustomLinkedList<>();
        CustomLinkedList<NodeCity> bestPath = new CustomLinkedList<>();

        DFS_shortest_recursive(start, destination, visited, currentPath, bestPath);

        return bestPath;
    }

    private void DFS_shortest_recursive(int current, int dest, boolean[] visited,
                                        CustomLinkedList<NodeCity> currentPath,
                                        CustomLinkedList<NodeCity> bestPath) {

        visited[current] = true;
        currentPath.add(cityNames.get(current));

        if (current == dest) {
            if (bestPath.size() == 0 ||
                    pathWeight(currentPath) < pathWeight(bestPath)) {
                bestPath.clear();
                for (int i = 0; i < currentPath.size(); i++)
                    bestPath.add(currentPath.get(i));
            }
        } else {
            CustomLinkedList<Edge> edges = adjList.get(current);
            for (int i = 0; i < edges.size(); i++) {
                int nextIndex = findIndex(edges.get(i).destination);
                if (!visited[nextIndex]) {
                    DFS_shortest_recursive(nextIndex, dest, visited, currentPath, bestPath);
                }
            }
        }

        visited[current] = false;
        currentPath.removeLast();
    }

    private int pathWeight(CustomLinkedList<NodeCity> path) {
        int total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            int index = findIndex(path.get(i));
            CustomLinkedList<Edge> edges = adjList.get(index);
            for (int j = 0; j < edges.size(); j++) {
                if (edges.get(j).destination.name.equals(path.get(i + 1).name)) {
                    total += edges.get(j).weight;
                    break;
                }
            }
        }
        return total;
    }

    // -------------------------
    // DIJKSTRA ALGORİTMASI
    // -------------------------
    public CustomLinkedList<NodeCity> dijkstra(int start, int destination) {

        int n = cityNames.size();
        int[] dist = new int[n];
        int[] parent = new int[n];
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            dist[i] = Integer.MAX_VALUE;
            parent[i] = -1;
        }
        dist[start] = 0;

        PriorityQueue<Integer> pq =
                new PriorityQueue<>(Comparator.comparingInt(a -> dist[a]));
        pq.add(start);

        while (!pq.isEmpty()) {
            int current = pq.poll();
            if (visited[current]) continue;
            visited[current] = true;

            if (current == destination) break;

            CustomLinkedList<Edge> edges = adjList.get(current);

            for (int i = 0; i < edges.size(); i++) {
                int nextIndex = findIndex(edges.get(i).destination);
                int newDist = dist[current] + edges.get(i).weight;

                if (newDist < dist[nextIndex]) {
                    dist[nextIndex] = newDist;
                    parent[nextIndex] = current;
                    pq.add(nextIndex);
                }
            }
        }

        return buildPath(parent, start, destination);
    }

    // -------------------------
    // PATH OLUŞTURMA (TERS → DÜZ)
    // -------------------------
    private CustomLinkedList<NodeCity> buildPath(int[] parent, int start, int dest) {
        CustomStack<NodeCity> temp = new CustomStack<>();
        CustomLinkedList<NodeCity> path = new CustomLinkedList<>();

        int idx = dest;
        while (idx != -1) {
            temp.push(cityNames.get(idx));
            idx = parent[idx];
        }
        while (!temp.isEmpty()) path.add(temp.pop());
        return path;
    }
}

