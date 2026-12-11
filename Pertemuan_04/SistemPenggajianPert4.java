package Pertemuan_04;

import java.util.Scanner;

// SESI 1: Introduction to Object-Oriented Programming
class Karyawan {
    
    // SESI 2: Data Type dan Variable
    String nama;
    String jabatan;
    int golongan;
    double gajiPokok;
    int jamLembur;
    double totalGaji;

    // SESI 4: Function and Parameter
    double hitungGajiTotal(double pokok, int lembur) {
        double upahLemburPerJam = 50000;
        
        // SESI 2: Expression (Operasi matematika)
        return pokok + (lembur * upahLemburPerJam);
    }

    void tampilkanData() { 
        System.out.println("\n========================================");
        System.out.println("          STRUK GAJI KARYAWAN           ");
        System.out.println("========================================");
        System.out.println("Nama Karyawan : " + nama);
        System.out.println("Golongan      : " + golongan);
        System.out.println("Jabatan       : " + jabatan);
        System.out.println("Gaji Pokok    : Rp " + gajiPokok);
        System.out.println("Jam Lembur    : " + jamLembur + " jam");
        System.out.println("Total Gaji    : Rp " + totalGaji);
        System.out.println("========================================");
    }
}

public class SistemPenggajianPert4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROGRAM MANAJEMEN & PENGGAJIAN KARYAWAN ===");
        
        Karyawan karyawan1 = new Karyawan();

        System.out.print("Masukkan Nama Karyawan   : ");
        karyawan1.nama = scanner.nextLine();

        System.out.print("Masukkan Jabatan (Manager/Supervisor/Staff): ");
        karyawan1.jabatan = scanner.nextLine();

        System.out.print("Masukkan Golongan (1/2/3) : ");
        karyawan1.golongan = scanner.nextInt();

        System.out.print("Masukkan Jam Lembur (jam) : ");
        karyawan1.jamLembur = scanner.nextInt();

        // SESI 3: Control Statement (SWITCH-CASE)
        switch (karyawan1.golongan) {
            case 1:
                karyawan1.gajiPokok = 4000000;
                break;
            case 2:
                karyawan1.gajiPokok = 5500000;
                break;
            case 3:
                karyawan1.gajiPokok = 7000000;
                break;
            default:
                karyawan1.gajiPokok = 3000000; 
                System.out.println("[Info] Golongan tidak valid, diatur ke default (Rp 3.000.000).");
                break;
        }

        // SESI 3: Control Statement (IF-ELSE)
        double bonusJabatan = 0;
        if (karyawan1.jabatan.equalsIgnoreCase("Manager")) {
            bonusJabatan = 1500000; 
            System.out.println("\n[Info] Karyawan adalah Manager, mendapat bonus tambahan Rp 1.500.000");
        } else if (karyawan1.jabatan.equalsIgnoreCase("Supervisor")) {
            bonusJabatan = 750000;  
            System.out.println("\n[Info] Karyawan adalah Supervisor, mendapat bonus tambahan Rp 750.000");
        } else {
            System.out.println("\n[Info] Karyawan Staff/Regular, tidak ada bonus jabatan.");
        }

        karyawan1.totalGaji = karyawan1.hitungGajiTotal(karyawan1.gajiPokok, karyawan1.jamLembur) + bonusJabatan;
        
        karyawan1.tampilkanData();

        scanner.close();
    }
}