public class Main {
    static class Node {
        int data; Node next;
        Node(int data) { this.data = data; }
    }

    static Node append(Node head, int value) {
        Node node = new Node(value);
        if (head == null) return node;
        Node current = head;
        while (current.next != null) current = current.next;
        current.next = node;
        return head;
    }

    static Node reverse(Node head) {
        Node previous = null, current = head;
        while (current != null) {
            Node next = current.next;
            current.next = previous;
            previous = current;
            current = next;
        }
        return previous;
    }

    static void print(Node head) {
        while (head != null) { System.out.print(head.data + " -> "); head = head.next; }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Node head = null;
        for (int x : new int[]{10, 20, 30, 40}) head = append(head, x);
        System.out.print("Original: "); print(head);
        head = reverse(head);
        System.out.print("Reversed: "); print(head);
    }
}
