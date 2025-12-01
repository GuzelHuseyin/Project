package TermProject1;

/**
 * Custom Stack implemented with LinkedList
 * Time Complexities:
 * - push(): O(1)
 * - pop(): O(1)
 * - peek(): O(1)
 * - isEmpty(): O(1)
 */
public class CustomStack<T> {
    private Node<T> top;

    public CustomStack() {
        top = null; // O(1)
    }

    public void push(T data) { // O(1)
        Node<T> newNode = new Node<>(data);
        newNode.next = top;
        top = newNode;
    }

    public T pop() { // O(1)
        if (top == null) return null;
        T value = top.data;
        top = top.next;
        return value;
    }

    public T peek() { // O(1)
        return (top == null) ? null : top.data;
    }

    public boolean isEmpty() { // O(1)
        return top == null;
    }
}

