package TermProject1;
/**
 * Edge class (weighted connection between cities)
 * Time Complexity: Creating edge O(1)
 */
public class Edge {
    public NodeCity destination;
    public int weight;

    public Edge(NodeCity destination, int weight) {
        this.destination = destination; // O(1)
        this.weight = weight;           // O(1)
    }
}

