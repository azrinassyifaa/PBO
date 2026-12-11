package QuizUTS;

import java.util.Scanner;

class Buku {
    String judul;
    String penulis;
    int tahunTerbit;


public Buku (String judul, String penulis, int tahunTerbit){
    this.judul = judul;
    this.penulis = penulis;
    this.tahunTerbit = tahunTerbit;
}

public void tampilanInfo () {
    System.out.println ("==== Tampilan Buku ====");
    System.out.println ("Judul Buku     :" + this.judul);
    System.out.println ("Penulis        :" + this.penulis);
    System.out.println ("Tahun Terbit   :" + this.tahunTerbit);
    System.out.println();
}
    public static void main(String[] args) {
        Buku buku1 = new Buku ("Atomic Habits", "James Clear", 2018 );
        Buku buku2 = new Buku ("Kunci Sukses", "Azrina", 2026);

        buku1.tampilanInfo();
        buku2.tampilanInfo();
    }
}