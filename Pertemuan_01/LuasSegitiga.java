package Pertemuan_01;

public class LuasSegitiga {
    // Fungsi menghitung luas segitiga
    static double hitungLuas(double alas, double tinggi) {
        return 0.5 * alas * tinggi;
    }

    public static void main(String[] args) {
        double alas = 10;
        double tinggi = 5;
        double luas = hitungLuas(alas, tinggi);

        System.out.println("Alas   = " + alas);
        System.out.println("Tinggi = " + tinggi);
        System.out.println("Luas   = " + luas);
    }
}