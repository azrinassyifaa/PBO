package Pertemuan_10;

public class MainFauna {
    public static void main(String[] args) {
        // Polymorphism: variabel bertipe superclass Fauna menampung objek subclass
        Fauna f1 = new HewanBerjalan("Rusa", "Darat", 4);
        Fauna f2 = new HewanBerenang("Ikan Koi", "Air Tawar", "sirip dada dan ekor");
        Fauna f3 = new HewanTerbang("Elang Jawa", "Hutan dan Pegunungan", 1.8);

        Fauna[] daftarFauna = { f1, f2, f3 };

        System.out.println("=== Implementasi Polymorphism Fauna ===");
        for (Fauna f : daftarFauna) {
            f.tampilkanInfo();
            System.out.println("--------------------------------");
        }
    }
}
