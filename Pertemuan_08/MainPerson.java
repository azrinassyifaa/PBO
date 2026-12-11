package Pertemuan_08;

// Superclass
class Person {
    String nama;
    int umur;

    void perkenalan() {
        System.out.println("Halo, nama saya " + nama + ", umur " + umur + " tahun.");
    }
}

// Subclass 1
class Mahasiswa extends Person {
    String jurusan = "Teknik Informatika";

    void infoMahasiswa() {
        System.out.println("Status: Mahasiswa | Jurusan: " + jurusan);
    }
}

// Subclass 2
class Dosen extends Person {
    String mataKuliah = "Pemrograman Berorientasi Objek";

    void infoDosen() {
        System.out.println("Status: Dosen | Mengampu: " + mataKuliah);
    }
}

public class MainPerson {
    public static void main(String[] args) {
        Mahasiswa mhs = new Mahasiswa();
        mhs.nama = "Azrina";
        mhs.umur = 19;
        mhs.perkenalan();
        mhs.infoMahasiswa();

        System.out.println("--------------------------------");

        Dosen dsn = new Dosen();
        dsn.nama = "Dewi";
        dsn.umur = 35;
        dsn.perkenalan();
        dsn.infoDosen();
    }
}