package Pertemuan_05;

import java.util.Scanner;

class Karyawan{
    String nama;
    String jabatan;
    int golongan;
    double gajiPokok;
    int jamLembur;
    double potonganKoperasi; 
    double totalGaji;
    
    double HitungTotalGaji(double pokok, int lembur, double potongan) {
        double UpahLembur = 50000;
        
        return (pokok + (lembur * UpahLembur)) - potongan;
    }

    void tampilData () {
        System.out.println("\n            STRUK GAJI          ");
        System.out.println("Nama              : "+ nama);
        System.out.println("Jabatan           : "+ jabatan);
        System.out.println("Golongan          : "+ golongan);
        System.out.println("Gaji Pokok        : Rp "+ gajiPokok);
        System.out.println("Jam Lembur        : "+ jamLembur + " jam");
        System.out.println("Potongan Koperasi : Rp "+ potonganKoperasi); 
        System.out.println("Total Gaji Bersih : Rp "+ totalGaji);
    }
}

public class SistemPenggajian {
    public static void main (String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println ("           Sistem Penggajian       ");

        Karyawan karyawan1 = new Karyawan();

        System.out.print("Masukkan Nama           : ");
        karyawan1.nama = scanner.nextLine();

        System.out.print("Masukkan Jabatan        : ");
        karyawan1.jabatan = scanner.nextLine();

        System.out.print("Masukkan Golongan       : ");
        karyawan1.golongan = scanner.nextInt();

        System.out.print("Masukkan Jam Lembur     : ");
        karyawan1.jamLembur = scanner.nextInt();

        // CHALLENGE: PEMINJAMAN KOPERASI
        System.out.print("Apakah ada pinjaman koperasi? (Y/T) : ");
        String cekPinjaman = scanner.next(); // Membaca input Y atau T
        
        if(cekPinjaman.equalsIgnoreCase("Y")){
            System.out.print("Masukkan nominal pinjaman : ");
            karyawan1.potonganKoperasi = scanner.nextDouble();
        } else {
            karyawan1.potonganKoperasi = 0; // Jika T, tidak ada potongan
        }

        switch (karyawan1.golongan){
            case 1:
                karyawan1.gajiPokok = 5000000;
                break;
            case 2:
                karyawan1.gajiPokok = 4500000;
                break;
            case 3:
                karyawan1.gajiPokok = 4000000;
                break;
            default:
                karyawan1.gajiPokok = 3500000;
                System.out.println("Golongan tidak valid akan otomatis Rp 3.500.000");
                break;
        }

        double bonusJabatan = 0;
        if (karyawan1.jabatan.equalsIgnoreCase("Manajer")){
            bonusJabatan = 1500000;
            System.out.println("Jabatan Karyawan adalah Manajer");
        } else if (karyawan1.jabatan.equalsIgnoreCase("Supervisor")){
            bonusJabatan = 1000000;
            System.out.println("Jabatan Karyawan adalah Supervisor");
        } else {
            System.out.println("Jabatan Karyawan adalah Staff, tidak mendapat bonus");
        }

        karyawan1.totalGaji = karyawan1.HitungTotalGaji(karyawan1.gajiPokok, karyawan1.jamLembur, karyawan1.potonganKoperasi) + bonusJabatan;

        karyawan1.tampilData();

        scanner.close();
    }
}