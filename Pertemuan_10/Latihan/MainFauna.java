package Pertemuan_10.Latihan;

import java.util.Scanner;

public class MainFauna {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("=== INPUT DATA FAUNA (POLYMORPHISM) ===");

        // 1. Input Hewan Berjalan
        System.out.println("\n--- Hewan Berjalan ---");
        System.out.print("Nama hewan        : ");
        String namaJalan = input.nextLine();
        System.out.print("Habitat utama     : ");
        String habitatJalan = input.nextLine();
        System.out.print("Jumlah kaki       : ");
        int jumlahKaki = input.nextInt();
        input.nextLine(); // membersihkan sisa newline setelah nextInt()

        Fauna hewanJalan = new HewanBerjalan(namaJalan, habitatJalan, jumlahKaki);

        // 2. Input Hewan Berenang
        System.out.println("\n--- Hewan Berenang ---");
        System.out.print("Nama hewan        : ");
        String namaRenang = input.nextLine();
        System.out.print("Habitat utama     : ");
        String habitatRenang = input.nextLine();
        System.out.print("Jenis sirip       : ");
        String jenisSirip = input.nextLine();

        Fauna hewanRenang = new HewanBerenang(namaRenang, habitatRenang, jenisSirip);

        // 3. Input Hewan Terbang
        System.out.println("\n--- Hewan Terbang ---");
        System.out.print("Nama hewan        : ");
        String namaTerbang = input.nextLine();
        System.out.print("Habitat utama     : ");
        String habitatTerbang = input.nextLine();
        System.out.print("Rentang sayap (m) : ");
        double rentangSayap = input.nextDouble();
        input.nextLine(); // membersihkan sisa newline setelah nextDouble()

        Fauna hewanTerbang = new HewanTerbang(namaTerbang, habitatTerbang, rentangSayap);

        // Demonstrasi Polymorphism dari input user
        Fauna[] daftarFauna = { hewanJalan, hewanRenang, hewanTerbang };

        System.out.println("\n=== HASIL DEMO POLYMORPHISM ===");
        for (Fauna f : daftarFauna) {
            f.tampilkanInfo();
            System.out.println("--------------------------------");
        }

        input.close();
    }
}