public class ExcuseLetterStack {
    ExcuseLetter[] stack;
    int top;
    int size;

    // Constructor
    ExcuseLetterStack(int size) {
        this.size = size;
        stack = new ExcuseLetter[size];
        top = -1;
    }

    boolean isFull() {
        return top == size - 1;
    }

    boolean isEmpty() {
        return top == -1;
    }

    // Push (tambah surat)
    void push(ExcuseLetter letter) {
        if (!isFull()) {
            stack[++top] = letter;
            System.out.println("Excuse letter submitted!");
        } else {
            System.out.println("Stack is FULL!");
        }
    }

    // Pop (proses surat terbaru)
    ExcuseLetter pop() {
        if (!isEmpty()) {
            return stack[top--];
        } else {
            System.out.println("No data!");
            return null;
        }
    }

    // Peek (lihat surat terbaru)
    ExcuseLetter peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            return null;
        }
    }

    // Cari berdasarkan nama
    void search(String name) {
        boolean found = false;

        for (int i = 0; i <= top; i++) {
            if (stack[i].name.equalsIgnoreCase(name)) {
                System.out.println("Letter found:");
                stack[i].print();
                found = true;
            }
        }

        if (!found) {
            System.out.println("Letter not found!");
        }
    }
}