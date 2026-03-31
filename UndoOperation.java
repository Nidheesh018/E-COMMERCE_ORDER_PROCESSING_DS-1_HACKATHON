public class UndoOperation {

    int stack[] = new int[1000];
    int top = -1;

    void push(int x) {
        stack[++top] = x;
    }

    void pop() {
        if (top == -1) {
            System.out.println("NOTHING TO UNDO");
            return;
        }

        System.out.println("UNDO: " + stack[top--]);
    }
}