import java.time.LocalDate;

public class Test {
    public static void main(String[] args) {
        //KELAS MANUSIA
        Manusia a1 = new Manusia("Budi", "1234567890", true, true);
        System.out.println(a1.toString());

        System.out.println();

        Manusia a2 = new Manusia("Siti", "0987654321", false, true);
        System.out.println(a2.toString());

        System.out.println();

        Manusia a3 = new Manusia("Andi", "1122334455", true, false);
        System.out.println(a3.toString());

        System.out.println();

        //KELAS MAHASISWA FILKOM
        MahasiswaFILKOM b1 = new MahasiswaFILKOM("255150701111006", 2.5, "Naomi", "0987654321", false, false);
        System.out.println(b1.toString());

        System.out.println();

        MahasiswaFILKOM b2 = new MahasiswaFILKOM("255150701111006", 3.5, "Naomi", "1234567890", false, false);
        System.out.println(b2.toString());

        System.out.println();

        MahasiswaFILKOM b3 = new MahasiswaFILKOM("255150701111006", 4.0, "Naomi", "0987654321", false, false);
        System.out.println(b3.toString());

        System.out.println();

        //KELAS PEKERJA
        Pekerja c1 = new Pekerja(5000, LocalDate.of(2024, 1, 1), 2, "Siti", "1122334455", false, true);
        System.out.println(c1.toString());

        System.out.println();

        Pekerja c2 = new Pekerja(7000, LocalDate.of(2017, 1, 1), 0, "Andi", "6677889900", true, false);
        System.out.println(c2.toString());

        System.out.println();

        Pekerja c3 = new Pekerja(9000, LocalDate.of(2006, 1, 1), 10, "Budi", "1234567890", true, true);
        System.out.println(c3.toString());

        System.out.println();

        //KELAS MANAGER
        Manager d = new Manager("IT", 7500, LocalDate.of(2011, 1, 1), 3, "Joko", "6677889900", true, true);
        System.out.println(d.toString());
    }
}
