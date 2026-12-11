package Pertemuan_03;

import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan sebuah bilangan bulat: ");
        int bilangan = input.nextInt();
        
        // Percabangan if-else menggunakan operator modulus (%)
        if (bilangan % 2 == 0) {
            System.out.println(bilangan + " adalah bilangan Genap.");
        } else {
            System.out.println(bilangan + " adalah bilangan Ganjil.");
        }
        
        input.close();
    }
}