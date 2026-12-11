package Pertemuan_10.Project;

public class DataKaryawan {
    protected String nama;
    protected String jabatan;
    protected int golongan;

    public DataKaryawan(String nama, String jabatan, int golongan) {
        this.nama = nama;
        this.jabatan = jabatan;
        this.golongan = golongan;
    }

    public void setNama(String nama) { this.nama = nama; }
    public String getNama() { return nama; }

    public void setJabatan(String jabatan) { this.jabatan = jabatan; }
    public String getJabatan() { return jabatan; }

    public void setGolongan(int golongan) { this.golongan = golongan; }
    public int getGolongan() { return golongan; }

    public void tampilkanProfil() {
        System.out.println("Nama     : " + nama);
        System.out.println("Jabatan  : " + jabatan);
        System.out.println("Golongan : " + golongan);
    }

    // Method polymorphic untuk tunjangan tambahan berdasarkan jenis karyawan
    public double hitungTunjanganTambahan() {
        return 0;
    }
}
