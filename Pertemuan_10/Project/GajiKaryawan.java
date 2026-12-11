package Pertemuan_10.Project;

public class GajiKaryawan {
    private double gajiPokok;
    private int jamLembur;
    private double potonganKoperasi;
    private double totalGaji;

    public GajiKaryawan(int jamLembur, double potonganKoperasi) {
        this.jamLembur = jamLembur;
        this.potonganKoperasi = potonganKoperasi;
    }

    public void setGajiPokok(double gajiPokok) { this.gajiPokok = gajiPokok; }
    public double getGajiPokok() { return gajiPokok; }

    public void setJamLembur(int jamLembur) { this.jamLembur = jamLembur; }
    public int getJamLembur() { return jamLembur; }

    public void setPotonganKoperasi(double potonganKoperasi) { this.potonganKoperasi = potonganKoperasi; }
    public double getPotonganKoperasi() { return potonganKoperasi; }

    public void setTotalGaji(double totalGaji) { this.totalGaji = totalGaji; }
    public double getTotalGaji() { return totalGaji; }

    public double hitungTotalGaji(double pokok, int lembur, double potongan) {
        double upahLembur = 50000;
        return (pokok + (lembur * upahLembur)) - potongan;
    }

    public double hitungTotalGaji(double pokok, int lembur, double potongan, double bonusDanTunjangan) {
        return hitungTotalGaji(pokok, lembur, potongan) + bonusDanTunjangan;
    }
}
