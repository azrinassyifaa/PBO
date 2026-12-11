package Pertemuan_03;

import java.util.Scanner;

public class ProgramDiskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan total pembelian (Rp): ");
        double totalBelanja = input.nextDouble();
        double diskon = 0;
        double totalBayar;
        
        // Percabangan if-else if bertingkat untuk besaran diskon
        if (totalBelanja >= 500000) {
            diskon = 0.20 * totalBelanja; // Diskon 20%
            System.out.println("Selamat! Anda mendapatkan diskon 20%.");
        } else if (totalBelanja >= 250000) {
            diskon = 0.10 * totalBelanja; // Diskon 10%
            System.out.println("Selamat! Anda mendapatkan diskon 10%.");
        } else {
            diskon = 0;
            System.out.println("Anda tidak mendapatkan diskon.");
        }
        
        totalBayar = totalBelanja - diskon;
        System.out.println("Besar Diskon: Rp " + diskon);
        System.out.println("Total yang harus dibayar: Rp " + totalBayar);
        
        input.close();
    }
}