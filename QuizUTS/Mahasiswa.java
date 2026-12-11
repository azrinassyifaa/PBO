package QuizUTS;

import java.util.Scanner;

class Mahasiswa {
    private int nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUTS;
    private double nilaiUAS;

    public Mahasiswa(int nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama; 

        setnilaiTugas(nilaiTugas);
        setnilaiUTS(nilaiUTS);
        setnilaiUAS(nilaiUAS);
    }

    public void setnilaiTugas (double nilaiTugas) {
        if (nilaiTugas >= 0 && nilaiTugas <=100) {
            this.nilaiTugas = nilaiTugas;
        } 
        else { 
            System.out.println("Nilai Tugas tidak valid, nilai harus 0-100!");
        }
    }  
    
    public double getnilaiTugas(){
        return this.nilaiTugas;
    }

    public void setnilaiUTS (double nilaiUTS) {
        if (nilaiUTS >= 0 && nilaiUTS <=100) {
            this.nilaiUTS = nilaiUTS;
        } 
        else { 
            System.out.println("Nilai UTS tidak valid, nilai harus 0-100!");
        }
    }    

    public double getnilaiUTS (){
        return this.nilaiUTS;
    }

    public void setnilaiUAS (double nilaiUAS) {
        if (nilaiUAS >= 0 && nilaiUAS <=100) {
            this.nilaiUAS = nilaiUAS;
        } 
        else { 
            System.out.println("Nilai UAS tidak valid, nilai harus 0-100!");
        }
    }

    public double getnilaiUAS (){
        return this.nilaiUAS;
    }

    public double hitungnilaiAkhir() {
        return (this.nilaiTugas * 0.3) + (this.nilaiUTS * 0.3) + (this.nilaiUAS * 0.4);
    }

    public String tentukanStatus() {
        if (hitungnilaiAkhir() >= 60) {
            return "LULUS";
        } else {
            return "TIDAK LULUS";
        }
    }
}