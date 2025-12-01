package TermProject1;
/**
 * City Node class
 * Time Complexity: O(1)
 */
public class NodeCity {
    public String name;

    public NodeCity(String name) {
        this.name = name; // O(1)
    }

    @Override
    public String toString() {
        return name;
    }
}

