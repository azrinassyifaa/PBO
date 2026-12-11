package Pertemuan_10.Latihan;

public class HewanBerenang extends Fauna {
    private String jenisSirip;

    public HewanBerenang(String nama, String habitatUtama, String jenisSirip) {
        super(nama, habitatUtama);
        this.jenisSirip = jenisSirip;
    }

    public String getJenisSirip() {
        return jenisSirip;
    }

    public void setJenisSirip(String jenisSirip) {
        this.jenisSirip = jenisSirip;
    }

    @Override
    public void bergerak() {
        System.out.println(nama + " bergerak dengan berenang di air menggunakan " + jenisSirip + ".");
    }
}
