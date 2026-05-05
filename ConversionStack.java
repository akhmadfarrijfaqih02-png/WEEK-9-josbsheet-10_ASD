public class ConversionStack {
    int[] stack;
    int top;
    int size;

    public ConversionStack() {
        size = 32;
        stack = new int[size];
        top = -1;
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == size - 1;
    }

    void push(int data) {
        if (!isFull()) {
            top++;
            stack[top] = data;
        }
    }

    int pop() {
        if (!isEmpty()) {
            return stack[top--];
        } else {
            return -1;
        }
    }
}