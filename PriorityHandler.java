public class PriorityHandler {

    int heap[] = new int[1000];
    int size = 0;

    void insert(int x) {
        heap[size] = x;
        int i = size++;

        while (i > 0 && heap[(i - 1) / 2] > heap[i]) {
            int t = heap[i];
            heap[i] = heap[(i - 1) / 2];
            heap[(i - 1) / 2] = t;
            i = (i - 1) / 2;
        }
    }

    void delete() {
        if (size == 0) return;

        System.out.println("Processed: " + heap[0]);
        heap[0] = heap[--size];

        int i = 0;
        while (2 * i + 1 < size) {
            int l = 2 * i + 1, r = 2 * i + 2, s = l;

            if (r < size && heap[r] < heap[l]) s = r;

            if (heap[i] <= heap[s]) break;

            int t = heap[i];
            heap[i] = heap[s];
            heap[s] = t;

            i = s;
        }
    }
}