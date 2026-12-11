package Pertemuan_10.Latihan;

public class HewanTerbang extends Fauna {
    private double rentangSayapMeter;

    public HewanTerbang(String nama, String habitatUtama, double rentangSayapMeter) {
        super(nama, habitatUtama);
        this.rentangSayapMeter = rentangSayapMeter;
    }

    public double getRentangSayapMeter() {
        return rentangSayapMeter;
    }

    public void setRentangSayapMeter(double rentangSayapMeter) {
        this.rentangSayapMeter = rentangSayapMeter;
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak dengan terbang di udara dengan rentang sayap " + rentangSayapMeter + " m.");
    }
}
