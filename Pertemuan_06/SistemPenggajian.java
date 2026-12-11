package Pertemuan_06;

import java.util.Scanner;

public class SistemPenggajian {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("         Sistem Penggajian       ");

        // Input data dari pengguna
        System.out.print("Masukkan Nama           : ");
        String namaInput = scanner.nextLine();

        System.out.print("Masukkan Jabatan        : ");
        String jabatanInput = scanner.nextLine();

        System.out.print("Masukkan Golongan       : ");
        int golonganInput = scanner.nextInt();

        System.out.print("Masukkan Jam Lembur     : ");
        int lemburInput = scanner.nextInt();

        // Challenge: Peminjaman Koperasi
        System.out.print("Apakah ada pinjaman koperasi? (Y/T) : ");
        String cekPinjaman = scanner.next();
        
        double potonganInput = 0;
        if(cekPinjaman.equalsIgnoreCase("Y")){
            System.out.print("Masukkan nominal pinjaman : ");
            potonganInput = scanner.nextDouble();
        }

        // INSTANSIASI OBJEK MENGGUNAKAN KONSTRUKTOR
        DataKaryawan karyawan = new DataKaryawan(namaInput, jabatanInput, golonganInput);
        GajiKaryawan gaji = new GajiKaryawan(lemburInput, potonganInput);

        // Control Statement (Switch-Case untuk Gaji Pokok berdasarkan Golongan)
        double tempGajiPokok = 0;
        switch (karyawan.getGolongan()){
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
                System.out.println("Golongan tidak valid akan otomatis Rp 3.500.000");
                break;
        }
        gaji.setGajiPokok(tempGajiPokok);

        // Control Statement (If-Else untuk Bonus Jabatan)
        double bonusJabatan = 0;
        if (karyawan.getJabatan().equalsIgnoreCase("Manajer")){
            bonusJabatan = 1500000;
            System.out.println("Jabatan Karyawan adalah Manajer");
        } else if (karyawan.getJabatan().equalsIgnoreCase("Supervisor")){
            bonusJabatan = 1000000;
            System.out.println("Jabatan Karyawan adalah Supervisor");
        } else {
            System.out.println("Jabatan Karyawan adalah Staff, tidak mendapat bonus");
        }
 
        // Kalkulasi Total Gaji
        double hasilGaji = gaji.hitungTotalGaji(gaji.getGajiPokok(), gaji.getJamLembur(), gaji.getPotonganKoperasi()) + bonusJabatan;
        gaji.setTotalGaji(hasilGaji);

        // Menampilkan Output / Struk Gaji
        System.out.println("\n            STRUK GAJI          ");
        System.out.println("Nama              : "+ karyawan.getNama());
        System.out.println("Jabatan           : "+ karyawan.getJabatan());
        System.out.println("Golongan          : "+ karyawan.getGolongan());
        System.out.println("Gaji Pokok        : Rp "+ gaji.getGajiPokok());
        System.out.println("Jam Lembur        : "+ gaji.getJamLembur() + " jam");
        System.out.println("Potongan Koperasi : Rp "+ gaji.getPotonganKoperasi()); 
        System.out.println("Total Gaji Bersih : Rp "+ gaji.getTotalGaji());

        scanner.close();
    }
}