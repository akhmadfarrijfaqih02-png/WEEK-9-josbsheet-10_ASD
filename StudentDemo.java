import java.util.Scanner;

public class StudentDemo {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        StudentAssignmentStack stack = new StudentAssignmentStack(5);

        int choice;

        do {
            System.out.println("\nMENU:");
            System.out.println("1. Submit Assignment");
            System.out.println("2. Grade Assignment");
            System.out.println("3. View Top Assignment");
            System.out.println("4. View All Assignments");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = scan.nextLine();

                    System.out.print("NIM: ");
                    String nim = scan.nextLine();

                    System.out.print("Class: ");
                    String className = scan.nextLine();

                    Student s = new Student(nim, name, className);
                    stack.push(s);
                    break;

                case 2:
                    Student graded = stack.pop();
                    if (graded != null) {
                        System.out.println("Grading: " + graded.name);
                        System.out.print("Input grade: ");
                        int grade = scan.nextInt();

                        graded.grading(grade);

                        System.out.println("Grade: " + grade);

                        String binary = stack.convertToBinary(grade);
                        System.out.println("Binary: " + binary);
                    }
                    break;

                case 3:
                    Student top = stack.peek();
                    if (top != null) {
                        System.out.println("Top assignment: " + top.name);
                    } else {
                        System.out.println("No data!");
                    }
                    break;

                case 4:
                    stack.print();
                    break;
            }

        } while (choice != 0);

        System.out.println("Program selesai.");
    }
}