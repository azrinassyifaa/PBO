package Pertemuan_10.Project;

import java.util.Scanner;

public class SistemPenggajian {

    public static void tampilkanStrukGaji(DataKaryawan k, GajiKaryawan g, double bonus, double tunjanganTambahan) {
        System.out.println("\n--- STRUK GAJI KARYAWAN ---");
        k.tampilkanProfil(); 
        System.out.println();
        System.out.println("Gaji Pokok          : Rp " + g.getGajiPokok());
        System.out.println("Jam Lembur          : " + g.getJamLembur() + " jam");
        System.out.println("Potongan Koperasi   : Rp " + g.getPotonganKoperasi());
        System.out.println("Bonus Jabatan       : Rp " + bonus);
        System.out.println("Tunjangan Status    : Rp " + tunjanganTambahan);
        System.out.println("----------------------------------------");
        System.out.println("TOTAL GAJI          : Rp " + g.getTotalGaji());
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== PROGRAM SISTEM PENGGAJIAN ===");
        System.out.print("Masukkan jumlah karyawan yang akan diproses : ");
        int jumlahKaryawan = scanner.nextInt();
        scanner.nextLine(); 

        // Array bertipe superclass DataKaryawan untuk menampung berbagai subclass secara polimorfik
        DataKaryawan[] daftarKaryawan = new DataKaryawan[jumlahKaryawan];
        GajiKaryawan[] daftarGaji = new GajiKaryawan[jumlahKaryawan];
        double[] daftarBonus = new double[jumlahKaryawan];

        for (int i = 0; i < jumlahKaryawan; i++) {
            System.out.println("\n--- MASUKKAN DATA KARYAWAN KE-" + (i + 1) + " ---");
            System.out.print("Masukkan Nama       : ");
            String namaInput = scanner.nextLine();

            System.out.print("Masukkan Jabatan    : ");
            String jabatanInput = scanner.nextLine();

            System.out.print("Masukkan Golongan   : ");
            int golonganInput = scanner.nextInt();

            System.out.print("Jenis Karyawan (1 = Tetap, 2 = Kontrak) : ");
            int jenisKaryawan = scanner.nextInt();

            if (jenisKaryawan == 1) {
                System.out.print("Masukkan Tunjangan Kesehatan : ");
                double tunjanganKesehatan = scanner.nextDouble();
                daftarKaryawan[i] = new KaryawanTetap(namaInput, jabatanInput, golonganInput, tunjanganKesehatan);
            } else {
                System.out.print("Masukkan Durasi Kontrak (bulan) : ");
                int durasi = scanner.nextInt();
                daftarKaryawan[i] = new KaryawanKontrak(namaInput, jabatanInput, golonganInput, durasi);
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
            scanner.nextLine(); 

            daftarGaji[i] = new GajiKaryawan(lemburInput, potonganInput);

            double tempGajiPokok;
            switch (daftarKaryawan[i].getGolongan()) {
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
            daftarGaji[i].setGajiPokok(tempGajiPokok);

            double bonusJabatan = 0;
            if (daftarKaryawan[i].getJabatan().equalsIgnoreCase("Manajer")) {
                bonusJabatan = 1500000;
                System.out.println("Jabatan Karyawan adalah Manajer");
            } else if (daftarKaryawan[i].getJabatan().equalsIgnoreCase("Supervisor")) {
                bonusJabatan = 1000000;
                System.out.println("Jabatan Karyawan adalah Supervisor");
            } else {
                System.out.println("Jabatan Karyawan adalah Staff, tidak mendapat bonus");
            }
            daftarBonus[i] = bonusJabatan;

            // Mengambil tunjangan tambahan secara polimorfik dari objek karyawan
            double tunjanganTambahan = daftarKaryawan[i].hitungTunjanganTambahan();

            // Memanggil method overloaded hitungTotalGaji()
            double hasilGaji = daftarGaji[i].hitungTotalGaji(
                daftarGaji[i].getGajiPokok(),
                daftarGaji[i].getJamLembur(),
                daftarGaji[i].getPotonganKoperasi(),
                bonusJabatan + tunjanganTambahan
            );
            daftarGaji[i].setTotalGaji(hasilGaji);
        }

        // Mencetak seluruh struk gaji menggunakan satu loop bertipe DataKaryawan
        for (int i = 0; i < jumlahKaryawan; i++) {
            tampilkanStrukGaji(
                daftarKaryawan[i],
                daftarGaji[i],
                daftarBonus[i],
                daftarKaryawan[i].hitungTunjanganTambahan()
            );
        }

        scanner.close();
    }
}
