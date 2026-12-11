package Pertemuan_07;

import java.util.Scanner;

public class SistemPenggajian {

    public static void tampilkanStrukGaji(DataKaryawan k, GajiKaryawan g, double bonus) {
        System.out.println("\n--- STRUK GAJI KARYAWAN ---");
        System.out.println("Nama             : " + k.getNama());
        System.out.println("Jabatan          : " + k.getJabatan());
        System.out.println("Golongan         : " + k.getGolongan());
        System.out.println("Gaji Pokok       : Rp " + g.getGajiPokok());
        System.out.println("Jam Lembur       : " + g.getJamLembur() + " jam");
        System.out.println("Potongan Koperasi: Rp " + g.getPotonganKoperasi());
        System.out.println("Bonus Jabatan    : Rp " + bonus);
        System.out.println("----------------------------------------");
        System.out.println("TOTAL GAJI       : Rp " + g.getTotalGaji());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROGRAM SISTEM PENGGAJIAN ===");
        
        System.out.println("\n--- MASUKKAN DATA KARYAWAN ---");
        System.out.print("Masukkan Nama       : ");
        String namaInput = scanner.nextLine();

        System.out.print("Masukkan Jabatan    : ");
        String jabatanInput = scanner.nextLine();

        System.out.print("Masukkan Golongan   : ");
        int golonganInput = scanner.nextInt();

        System.out.print("Masukkan Jam Lembur : ");
        int lemburInput = scanner.nextInt();

        System.out.print("Apakah ada pinjaman koperasi? (Y/T) : ");
        String cekPinjaman = scanner.next();

        double potonganInput = 0;
        if (cekPinjaman.equalsIgnoreCase("Y")) {
            System.out.print("Masukkan nominal pinjaman : ");
            potonganInput = scanner.nextDouble();
        }

        DataKaryawan karyawan = new DataKaryawan(namaInput, jabatanInput, golonganInput);
        GajiKaryawan gaji = new GajiKaryawan(lemburInput, potonganInput);

        double tempGajiPokok = 0;
        switch (karyawan.getGolongan()) {
            case 1:
                tempGajiPokok = 5000000;
                break;
            case 2:
                tempGajiPokok = 4500000;
                break;
            case 3:
                tempGajiPokok = 4000000;
                break;
            default:
                tempGajiPokok = 3500000;
                System.out.println("Golongan tidak valid, otomatis menjadi Rp 3.500.000");
                break;
        }
        gaji.setGajiPokok(tempGajiPokok);

        double bonusJabatan = 0;
        if (karyawan.getJabatan().equalsIgnoreCase("Manajer")) {
            bonusJabatan = 1500000;
            System.out.println("Jabatan Karyawan adalah Manajer");
        } else if (karyawan.getJabatan().equalsIgnoreCase("Supervisor")) {
            bonusJabatan = 1000000;
            System.out.println("Jabatan Karyawan adalah Supervisor");
        } else {
            System.out.println("Jabatan Karyawan adalah Staff, tidak mendapat bonus");
        }

        double hasilGaji = gaji.hitungTotalGaji(gaji.getGajiPokok(), gaji.getJamLembur(), gaji.getPotonganKoperasi(), bonusJabatan);
        gaji.setTotalGaji(hasilGaji);

        tampilkanStrukGaji(karyawan, gaji, bonusJabatan);
    }
}




//cara run
//1. cd C:\Users\ACER\Documents\JAVA\PBO
//2. javac Pertemuan7\DataKaryawan.java Pertemuan7\GajiKaryawan.java Pertemuan7\SistemPenggajian.java
//3. java Pertemuan7.SistemPenggajian


