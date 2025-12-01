package TermProject1;

/**
 * Custom LinkedList
 * Time Complexities:
 * - add(): O(n)
 * - get(): O(n)
 * - size(): O(n)
 */
public class CustomLinkedList<T> {
    // head artık private olmalı (encapsulation)
    private Node<T> head;

    public CustomLinkedList() {
        head = null;
    }

    // add: O(n)
    public void add(T data) {
        Node<T> newNode = new Node<>(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node<T> temp = head;
        while (temp.next != null) temp = temp.next;
        temp.next = newNode;
    }

    // get: O(n)
    public T get(int index) {
        Node<T> temp = head;
        for (int i = 0; temp != null; i++, temp = temp.next) {
            if (i == index) return temp.data;
        }
        return null;
    }

    // size: O(n)
    public int size() {
        int count = 0;
        Node<T> temp = head;
        while (temp != null) {
            count++;
            temp = temp.next;
        }
        return count;
    }

    /**
     * removeLast: remove last element from the list
     * Time Complexity: O(n)
     */
    public void removeLast() { // O(n)
        if (head == null) return;
        if (head.next == null) {
            head = null;
            return;
        }
        Node<T> temp = head;
        while (temp.next.next != null) temp = temp.next;
        temp.next = null;
    }

    /**
     * addFirst: helper for stack if needed (O(1))
     */
    public void addFirst(T data) { // O(1)
        Node<T> newNode = new Node<>(data);
        newNode.next = head;
        head = newNode;
    }

    /**
     * removeFirst: helper for stack/queue (O(1))
     */
    public T removeFirst() { // O(1)
        if (head == null) return null;
        T val = head.data;
        head = head.next;
        return val;
    }

    /**
     * peekHead: eğer Graph sınıfında baş düğüme ihtiyaç varsa, güvenli erişim sağlar
     * Time Complexity: O(1)
     */
    public T peekHead() { // O(1)
        return (head == null) ? null : head.data;
    }
    public void clear() {
        head = null;
    }

    // Eğer Graph içindeki kodların Node<T> referansına ihtiyaç duyuyorsa,
    // bunun yerine daha güvenli bir getHeadNode() sağlayabilirsin:
    // public Node<T> getHeadNode() { return head; }
}


