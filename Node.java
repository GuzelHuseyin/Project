package TermProject1;

/**
 * Generic Node class for LinkedList
 * Time Complexity:
 * - Creating a node: O(1)
 */
public class Node<T> {
    T data;
    Node<T> next;

    public Node(T data) {
        this.data = data; // O(1)
        this.next = null; // O(1)
    }
}

