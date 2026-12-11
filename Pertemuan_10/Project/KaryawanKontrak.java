package Pertemuan_10.Project;

public class KaryawanKontrak extends DataKaryawan {
    private int durasiKontrakBulan;

    public KaryawanKontrak(String nama, String jabatan, int golongan, int durasiKontrakBulan) {
        super(nama, jabatan, golongan);
        this.durasiKontrakBulan = durasiKontrakBulan;
    }

    public int getDurasiKontrakBulan() {
        return durasiKontrakBulan;
    }

    @Override
    public void tampilkanProfil() {
        super.tampilkanProfil();
        System.out.println("Status Karyawan  : Karyawan Kontrak");
        System.out.println("Durasi Kontrak   : " + durasiKontrakBulan + " bulan");
    }

    @Override
    public double hitungTunjanganTambahan() {
        return 300000;
    }
}
