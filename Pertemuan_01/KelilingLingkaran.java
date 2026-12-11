package Pertemuan_01;

public class KelilingLingkaran {
    // Fungsi menghitung keliling lingkaran
    static double hitungKeliling(double jariJari) {
        return 2 * Math.PI * jariJari;
    }

    public static void main(String[] args) {
        double jariJari = 7;   // nilai jari-jari
        double keliling = hitungKeliling(jariJari);

        System.out.println("Jari-jari = " + jariJari);
        System.out.println("Keliling Lingkaran = " + keliling);
    }
}