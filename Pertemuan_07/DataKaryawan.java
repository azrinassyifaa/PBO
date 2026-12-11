package Pertemuan_07;

public class DataKaryawan {
    // Enkapsulasi
    private String nama;
    private String jabatan;
    private int golongan;

    // KONSTRUKTOR (masuk heap)
    public DataKaryawan(String nama, String jabatan, int golongan) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.golongan = golongan;
    }

    // --- SETTER & GETTER ---
    public void setNama(String nama) { this.nama = nama; }
    public String getNama() { return nama; }

    public void setJabatan(String jabatan) { this.jabatan = jabatan; }
    public String getJabatan() { return jabatan; }

    public void setGolongan(int golongan) { this.golongan = golongan; }
    public int getGolongan() { return golongan; }
}