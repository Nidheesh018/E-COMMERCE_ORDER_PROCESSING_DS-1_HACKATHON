public class CircularQueue {

    int q[] = new int[1000];
    int front = -1, rear = -1;

    void enqueue(int x) {
        if ((rear + 1) % 1000 == front) {
            System.out.println("FULL");
            return;
        }

        if (front == -1) front = 0;
        rear = (rear + 1) % 1000;
        q[rear] = x;
    }

    void dequeue() {
        if (front == -1) {
            System.out.println("EMPTY");
            return;
        }

        System.out.println(q[front]);

        if (front == rear) front = rear = -1;
        else front = (front + 1) % 1000;
    }
}