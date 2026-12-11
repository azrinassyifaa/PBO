package Pertemuan_06;

public class DataKaryawan {
    // Enkapsulasi: Atribut private untuk profil karyawan
    private String nama;
    private String jabatan;
    private int golongan;

    // KONSTRUKTOR: Menginisialisasi data saat objek pertama kali dibuat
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