//Code yang sudah diperbaiki

package Pertemuan_11;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Soal3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();
                System.out.println("Umur: " + umur);
                break;
            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");
                sc.nextLine(); // Membersihkan input yang tidak valid dari buffer
            } catch (Exception e) {
                System.out.println("Terjadi kesalahan: " + e.getMessage());
                sc.nextLine();
            }
        }

        sc.close();
    }
}