package Pertemuan_01;

public class LuasPersegiPanjang {
    // Fungsi menghitung luas persegi panjang
    static int hitungLuas(int panjang, int lebar) {
        return panjang * lebar;
    }

    public static void main(String[] args) {
        int panjang = 8;
        int lebar = 4;
        int luas = hitungLuas(panjang, lebar);

        System.out.println("Panjang = " + panjang);
        System.out.println("Lebar   = " + lebar);
        System.out.println("Luas    = " + luas);
    }
}

