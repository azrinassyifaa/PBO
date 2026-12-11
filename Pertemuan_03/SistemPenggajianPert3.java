package Pertemuan_03;

import java.util.Scanner;

// SESI 1: Introduction to Object-Oriented Programming
class Karyawan {

    // SESI 2: Data Type dan Variable
    String nama;
    String jabatan;
    double gajiPokok;
    int jamLembur;
    double totalGaji;
}

public class SistemPenggajianPert3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROGRAM MANAJEMEN & PENGGAJIAN KARYAWAN ===");
        
        Karyawan karyawan1 = new Karyawan();

        System.out.print("Masukkan Nama Karyawan   : ");
        karyawan1.nama = scanner.nextLine();

        System.out.print("Masukkan Jabatan         : ");
        karyawan1.jabatan = scanner.nextLine();

        System.out.print("Masukkan Gaji Pokok      : ");
        karyawan1.gajiPokok = scanner.nextDouble();

        System.out.print("Masukkan Jam Lembur (jam): ");
        karyawan1.jamLembur = scanner.nextInt();

        // SESI 3: Control Statement
        double bonusJabatan = 0;
        if (karyawan1.jabatan.equalsIgnoreCase("Manager")) {
            bonusJabatan = 1500000;
            System.out.println("\n[Info] Karyawan adalah Manager, mendapat bonus tambahan Rp 1.500.000");
        } else if (karyawan1.jabatan.equalsIgnoreCase("Supervisor")) {
            bonusJabatan = 750000;
            System.out.println("\n[Info] Karyawan adalah Supervisor, mendapat bonus tambahan Rp 750.000");
        } else {
            System.out.println("\n[Info] Karyawan Regular, tidak ada bonus jabatan.");
        }

        // SESI 2: Expression (Operasi Matematika)
        double upahLemburPerJam = 50000;
        karyawan1.totalGaji = karyawan1.gajiPokok + (karyawan1.jamLembur * upahLemburPerJam) + bonusJabatan;

        System.out.println("\n========================================");
        System.out.println("          STRUK GAJI KARYAWAN           ");
        System.out.println("========================================");
        System.out.println("Nama Karyawan : " + karyawan1.nama);
        System.out.println("Jabatan       : " + karyawan1.jabatan);
        System.out.println("Gaji Pokok    : Rp " + karyawan1.gajiPokok);
        System.out.println("Jam Lembur    : " + karyawan1.jamLembur + " jam");
        System.out.println("Total Gaji    : Rp " + karyawan1.totalGaji);
        System.out.println("========================================");

        scanner.close();
    }
}