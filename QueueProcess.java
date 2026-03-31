public class QueueProcess {

    class Node {
        int data;
        Node next;
        Node(int d) { data = d; }
    }

    Node front = null, rear = null;

    void enqueue(int x) {
        Node t = new Node(x);

        if (rear == null) front = rear = t;
        else {
            rear.next = t;
            rear = t;
        }
    }

    void dequeue() {
        if (front == null) {
            System.out.println("EMPTY");
            return;
        }

        System.out.println("Processed: " + front.data);
        front = front.next;
    }
}