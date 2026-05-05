import java.time.LocalDate;
import java.util.Scanner;
import java.util.Stack;

public class ExcuseLetterDemo {
    // Simple data class for an excuse letter
    static class ExcuseLetter {
        private final String studentName;
        private final LocalDate date;
        private final String reason;
        private final int daysAbsent;

        ExcuseLetter(String studentName, LocalDate date, String reason, int daysAbsent) {
            this.studentName = studentName;
            this.date = date;
            this.reason = reason;
            this.daysAbsent = daysAbsent;
        }

        @Override
        public String toString() {
            return String.format("Nama: %s | Tanggal: %s | Hari: %d | Alasan: %s",
                    studentName, date, daysAbsent, reason);
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Stack<ExcuseLetter> stack = new Stack<>();
        boolean running = true;

        System.out.println("Demo Excuse Letter dengan konsep Stack (LIFO)");
        while (running) {
            System.out.println("\nMenu:");
            System.out.println("1. Tambah (push) surat izin");
            System.out.println("2. Ambil (pop) surat izin teratas");
            System.out.println("3. Lihat (peek) surat izin teratas");
            System.out.println("4. Tampilkan semua surat (dari teratas ke bawah)");
            System.out.println("5. Keluar");
            System.out.print("Pilih (1-5): ");

            String choice = in.nextLine().trim();
            switch (choice) {
                case "1":
                    System.out.print("Nama siswa: ");
                    String name = in.nextLine().trim();
                    System.out.print("Tanggal (yyyy-MM-dd), kosong = hari ini: ");
                    String dateInput = in.nextLine().trim();
                    LocalDate date = dateInput.isEmpty() ? LocalDate.now() : LocalDate.parse(dateInput);
                    System.out.print("Jumlah hari absen (angka): ");
                    int days = Integer.parseInt(in.nextLine().trim());
                    System.out.print("Alasan: ");
                    String reason = in.nextLine().trim();

                    ExcuseLetter newLetter = new ExcuseLetter(name, date, reason, days);
                    stack.push(newLetter);
                    System.out.println("Surat izin ditambahkan (push).");
                    break;

                case "2":
                    if (stack.isEmpty()) {
                        System.out.println("Stack kosong. Tidak ada surat untuk di-pop.");
                    } else {
                        ExcuseLetter removed = stack.pop();
                        System.out.println("Menghapus surat teratas:");
                        System.out.println(removed);
                    }
                    break;

                case "3":
                    if (stack.isEmpty()) {
                        System.out.println("Stack kosong.");
                    } else {
                        System.out.println("Surat teratas (peek):");
                        System.out.println(stack.peek());
                    }
                    break;

                case "4":
                    if (stack.isEmpty()) {
                        System.out.println("Tidak ada surat.");
                    } else {
                        System.out.println("Daftar surat (dari teratas ke bawah):");
                        // iterate from top to bottom
                        for (int i = stack.size() - 1; i >= 0; i--) {
                            System.out.printf("[%d] %s%n", stack.size() - i, stack.get(i));
                        }
                    }
                    break;

                case "5":
                    running = false;
                    System.out.println("Keluar. Terima kasih.");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        in.close();
    }
}   