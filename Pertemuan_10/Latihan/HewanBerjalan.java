package Pertemuan_10.Latihan;

public class HewanBerjalan extends Fauna {
    private int jumlahKaki;

    public HewanBerjalan(String nama, String habitatUtama, int jumlahKaki) {
        super(nama, habitatUtama);
        this.jumlahKaki = jumlahKaki;
    }

    public int getJumlahKaki() {
        return jumlahKaki;
    }

    public void setJumlahKaki(int jumlahKaki) {
        this.jumlahKaki = jumlahKaki;
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak dengan berjalan menggunakan " + jumlahKaki + " kaki.");
    }
}