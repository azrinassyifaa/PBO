package Pertemuan_07;

public class GajiKaryawan {
    private double gajiPokok;
    private int jamLembur;
    private double potonganKoperasi;
    private double totalGaji;

    public GajiKaryawan(int jamLembur, double potonganKoperasi) {
        this.jamLembur = jamLembur;
        this.potonganKoperasi = potonganKoperasi;
    }

    // --- SETTER & GETTER ---
    public void setGajiPokok(double gajiPokok) { this.gajiPokok = gajiPokok; }
    public double getGajiPokok() { return gajiPokok; }

    public void setJamLembur(int jamLembur) { this.jamLembur = jamLembur; }
    public int getJamLembur() { return jamLembur; }

    public void setPotonganKoperasi(double potonganKoperasi) { this.potonganKoperasi = potonganKoperasi; }
    public double getPotonganKoperasi() { return potonganKoperasi; }

    public void setTotalGaji(double totalGaji) { this.totalGaji = totalGaji; }
    public double getTotalGaji() { return totalGaji; }

    // MATERI PERTEMUAN 7
    public double hitungTotalGaji(double pokok, int lembur, double potongan, double bonus) {
        double upahLembur = 50000; 
        double totalSementara = (pokok + (lembur * upahLembur)) - potongan;
        return totalSementara + bonus;
    }
}