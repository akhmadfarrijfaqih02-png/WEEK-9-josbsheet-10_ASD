public class StudentAssignmentStack {
    Student[] stack;
    int top;
    int size;

   StudentAssignmentStack(int size) {
        this.size = size;
        stack = new Student[size];
        top = -1;
    }

    boolean isFull() {
        return top == size - 1;
    }

    boolean isEmpty() {
        return top == -1;
    }

    void push(Student std) {
        if (!isFull()) {
            stack[++top] = std;
            System.out.println(std.name + "'s assignment submitted!");
        } else {
            System.out.println("Stack is FULL!");
        }
    }

    Student pop() {
        if (!isEmpty()) {
            return stack[top--];
        } else {
            System.out.println("Stack is EMPTY!");
            return null;
        }
    }

    Student peek() {
        if (!isEmpty()) {
            return stack[top];
        } else {
            return null;
        }
    }

    void print() {
        if (isEmpty()) {
            System.out.println("No data!");
        } else {
            System.out.println("Assignment List:");
            for (int i = 0; i <= top; i++) {
                System.out.println(stack[i].nim + " - " + stack[i].name + " - " + stack[i].className);
            }
        }
    }

    // 🔥 Convert ke biner
    String convertToBinary(int grade) {
        ConversionStack cs = new ConversionStack();

        while (grade > 0) {
            cs.push(grade % 2);
            grade = grade / 2;
        }

        String result = "";
        while (!cs.isEmpty()) {
            result += cs.pop();
        }

        return result;
    }
}