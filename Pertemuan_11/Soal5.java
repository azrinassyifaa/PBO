package Pertemuan_11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan bilangan bulat a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan bulat b: ");
                int b = sc.nextInt();

                int hasil = a / b;
                System.out.println("Hasil " + a + " / " + b + " = " + hasil);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Input tidak valid! Harap masukkan bilangan bulat.");
                sc.nextLine(); // Membersihkan token/baris invalid agar tidak infinite loop
            } catch (ArithmeticException e) {
                System.out.println("Tidak bisa membagi dengan nol (b tidak boleh 0).");
            } finally {
                System.out.println("--- Proses pengecekan selesai ---");
            }
        }

        sc.close();
    }
}