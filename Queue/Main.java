public class Main {
    static class ArrayQueue {
        private final int[] data;
        private int front = 0, size = 0;
        ArrayQueue(int capacity) { data = new int[capacity]; }
        void enqueue(int value) {
            if (size == data.length) throw new IllegalStateException("Queue is full");
            data[(front + size) % data.length] = value; size++;
        }
        int dequeue() {
            if (size == 0) throw new IllegalStateException("Queue is empty");
            int value = data[front]; front = (front + 1) % data.length; size--;
            return value;
        }
        int peek() {
            if (size == 0) throw new IllegalStateException("Queue is empty");
            return data[front];
        }
        boolean isEmpty() { return size == 0; }
    }
    public static void main(String[] args) {
        ArrayQueue q = new ArrayQueue(5);
        q.enqueue(10); q.enqueue(20); q.enqueue(30);
        System.out.println("Front: " + q.peek());
        System.out.println("Removed: " + q.dequeue());
        System.out.println("New front: " + q.peek());
    }
}
