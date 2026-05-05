public class Student {
    String nim;
    String name;
    String className;
    int grade;

    // Constructor
    Student(String nim, String name, String className) {
        this.nim = nim;
        this.name = name;
        this.className = className;
        this.grade = -1; // belum dinilai
    }

    // Method untuk memberi nilai
    void grading(int grade) {
        this.grade = grade;
    }
}