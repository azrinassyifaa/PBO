package Pertemuan_10.Latihan;

public class Fauna {
    protected String nama;
    private String habitatUtama;

    public Fauna(String nama, String habitatUtama) {
        this.nama = nama;
        this.habitatUtama = habitatUtama;
    }

    public String getHabitatUtama() {
        return habitatUtama;
    }

    public void setHabitatUtama(String habitatUtama) {
        this.habitatUtama = habitatUtama;
    }

    public void bergerak() {
        System.out.println(nama + " sedang bergerak.");
    }

    public void tampilkanInfo() {
        System.out.println("Nama Fauna   : " + nama);
        System.out.println("Habitat Utama: " + getHabitatUtama());
        bergerak();
    }
}
