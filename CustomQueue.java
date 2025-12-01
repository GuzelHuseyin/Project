package TermProject1;

/**
 * Custom Queue implementation using LinkedList
 * Time Complexities:
 * - enqueue(): O(1)
 * - dequeue(): O(1)
 * - peek(): O(1)
 * - isEmpty(): O(1)
 */
public class CustomQueue<T> {
    private Node<T> front, rear;

    public CustomQueue() {
        front = rear = null; // O(1)
    }

    public void enqueue(T data) { // O(1)
        Node<T> newNode = new Node<>(data);
        if (rear == null) {
            front = rear = newNode;
            return;
        }
        rear.next = newNode;
        rear = newNode;
    }

    public T dequeue() { // O(1)
        if (front == null) return null;
        T data = front.data;
        front = front.next;
        if (front == null) rear = null;
        return data;
    }

    public T peek() { // O(1)
        return (front == null) ? null : front.data;
    }

    public boolean isEmpty() { // O(1)
        return front == null;
    }
}

