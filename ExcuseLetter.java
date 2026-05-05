public class ExcuseLetter {
    String id;
    String name;
    String className;
    char typeOfExcuse; // S = Sick, I = Izin lain
    int duration;

    // Constructor
    ExcuseLetter(String id, String name, String className, char typeOfExcuse, int duration) {
        this.id = id;
        this.name = name;
        this.className = className;
        this.typeOfExcuse = typeOfExcuse;
        this.duration = duration;
    }

    // Menampilkan data
    void print() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Class: " + className);
        System.out.println("Type: " + typeOfExcuse);
        System.out.println("Duration: " + duration + " days");
    }

    public String getName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getName'");
    }
}