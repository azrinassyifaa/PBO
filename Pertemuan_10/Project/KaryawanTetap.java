package Pertemuan_10.Project;

public class KaryawanTetap extends DataKaryawan {
    private double tunjanganKesehatan;

    public KaryawanTetap(String nama, String jabatan, int golongan, double tunjanganKesehatan) {
        super(nama, jabatan, golongan);
        this.tunjanganKesehatan = tunjanganKesehatan;
    }

    public double getTunjanganKesehatan() {
        return tunjanganKesehatan;
    }

    @Override
    public void tampilkanProfil() {
        super.tampilkanProfil();
        System.out.println("Status Karyawan  : Karyawan Tetap");
        System.out.println("Tunj. Kesehatan  : Rp " + tunjanganKesehatan);
    }

    @Override
    public double hitungTunjanganTambahan() {
        return tunjanganKesehatan;
    }
}
