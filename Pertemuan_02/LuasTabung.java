package Pertemuan_02;

import java.util.Scanner;

public class LuasTabung {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        double r, t;
        double luas;

        System.out.print("jari-jari = ");
        r = input.nextDouble();

        System.out.print("tinggi = ");
        t = input.nextDouble();

        luas = 2 * Math.PI * r * (r + t);
        System.out.print (" luas tabung = " + luas);

    }
}