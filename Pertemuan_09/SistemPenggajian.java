package Pertemuan_09;

import java.util.Scanner;

public class SistemPenggajian {

    public static void tampilkanStrukGaji(DataKaryawan k, GajiKaryawan g, double bonus, double tambahanTunjangan) {
        System.out.println("\n--- STRUK GAJI KARYAWAN ---");
        k.tampilkanProfil();
        System.out.println("");
        System.out.println("Gaji Pokok       : Rp " + g.getGajiPokok());
        System.out.println("Jam Lembur       : " + g.getJamLembur() + " jam");
        System.out.println("Potongan Koperasi: Rp " + g.getPotonganKoperasi());
        System.out.println("\nBonus Jabatan  : Rp " + bonus);
        System.out.println("Tunjangan Status : Rp " + tambahanTunjangan);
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

        System.out.print("Jenis Karyawan (1 = Tetap, 2 = Kontrak) : ");
        int jenisKaryawan = scanner.nextInt();

        double tunjanganStatus = 0;
        DataKaryawan karyawan;

        if (jenisKaryawan == 1) {
            System.out.print("Masukkan Tunjangan Kesehatan : ");
            tunjanganStatus = scanner.nextDouble();
            karyawan = new KaryawanTetap(namaInput, jabatanInput, golonganInput, tunjanganStatus);
        } else {
            System.out.print("Masukkan Durasi Kontrak (bulan) : ");
            int durasi = scanner.nextInt();
            karyawan = new KaryawanKontrak(namaInput, jabatanInput, golonganInput, durasi);
        }

        System.out.print("Masukkan Jam Lembur : ");
        int lemburInput = scanner.nextInt();

        System.out.print("Apakah ada pinjaman koperasi? (Y/T) : ");
        String cekPinjaman = scanner.next();

        double potonganInput = 0;
        if (cekPinjaman.equalsIgnoreCase("Y")) {
            System.out.print("Masukkan nominal pinjaman : ");
            potonganInput = scanner.nextDouble();
        }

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

        double hasilGaji = gaji.hitungTotalGaji(
            gaji.getGajiPokok(),
            gaji.getJamLembur(),
            gaji.getPotonganKoperasi(),
            bonusJabatan + tunjanganStatus
        );
        gaji.setTotalGaji(hasilGaji);

        tampilkanStrukGaji(karyawan, gaji, bonusJabatan, tunjanganStatus);
    }
}

//cd C:\Users\ACER\Documents\JAVA\PBO
//javac Pertemuan9\DataKaryawan.java Pertemuan9\KaryawanTetap.java Pertemuan9\KaryawanKontrak.java Pertemuan9\GajiKaryawan.java Pertemuan9\SistemPenggajian.java
//java Pertemuan9.SistemPenggajian

//cd PBO
//javac Percobaan1\*.java
//java Percobaan1.SistemPenggajian