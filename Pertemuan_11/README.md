# Jawaban dari Soal Materi Exception Handling

## Soal 1 - Tebak Output (try, catch, finally)
### Output Console
```
A
C
D
E
```
### Penjelasan
Alasan "B" tidak tercetak adalah karena alur eksekusi di dalam blok try langsung terputus saat terjadi error:   

1. Baris 5 ("A"): Dieksekusi normal dan mencetak A.
2. Baris 6 (angka[3]): Array angka hanya memiliki 3 elemen (indeks 0, 1, dan 2). Mengakses indeks 3 langsung memicu ArrayIndexOutOfBoundsException.

3. Baris 7 ("B"): Dilewati (tidak dieksekusi) karena begitu exception muncul di baris 6, Java segera menghentikan sisa perintah di blok try dan melompat ke blok catch.

4. Blok catch & finally: Menangkap error tersebut lalu mencetak C, kemudian blok finally pasti dijalankan sehingga mencetak D.

5. Baris 13 ("E"): Karena exception sudah berhasil ditangani, program tidak crash dan lanjut mencetak E.

## Soal 2 - Identifikasi Jenis Exception
### Penjelasan

1. ``` int hasil = 15 / 0;``` = ArithmeticException (pembagian bilangan bulat dengan nol).

2. ```String nama = null; System.out.println(nama.length());``` =  NullPointerException (memanggil method pada referensi objek yang bernilai null).

3. ```int nilai = Integer.parseInt("sepuluh");``` = NumberFormatException (gagal mengonversi string yang bukan format angka valid menjadi int).

4. ```int[] data = {1, 2}; System.out.println(data[5]);``` = ArrayIndexOutOfBoundsException (mengakses indeks array di luar rentang valid 0 sampai 1).

## Soal 3 - Cari dan Perbaiki Bug (Debugging)

### Kode yang terdapat kesalahan
```
Scanner sc = new Scanner(System.in);
while (true) {
    try {
        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();
        System.out.println("Umur: " + umur);
        break;
    } catch (Exception e) {
        System.out.println("Terjadi error lain.");
    } catch (InputMismatchException e) {
        System.out.println("Harus berupa angka!");
    }
}
```

### 2 Kesalahan dalam Kode diatas

1. Urutan blok catch terbalik (Exception diletakkan sebelum InputMismatchException):
Exception adalah superclass (induk) dari InputMismatchException. Jika catch (Exception e) berada di atas, semua exception (termasuk InputMismatchException) akan langsung ditangkap di situ sehingga blok catch (InputMismatchException ...) di bawahnya menjadi unreachable dan menimbulkan compile error.

2. Buffer input Scanner tidak dibersihkan saat input tidak valid:
Saat user mengetik huruf/teks, sc.nextInt() gagal membaca dan token/baris input yang salah tersebut masih tertinggal di buffer Scanner. Pada iterasi berikutnya, sc.nextInt() akan membaca token yang sama lagi sehingga terjadi infinite loop (perulangan tak berujung). Selain itu, pada potongan soal juga ada beberapa typo/potongan baris (seperti System.out.print("Masukkan yang belum selesai dan break; yang berada di luar alur validasi yang benar).

### Kode yang telah diperbaiki
```
package Pertemuan_11.Soal;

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
``` 
## Soal 4 - Penggunaan throw dan throws
### Kode Java
``` 
package PBO.Pertemuan_11.Soal;

public class Soal4 {
    public static void tarikSaldo(int saldo, int jumlah) throws Exception {
        if (jumlah <= 0) {
            throw new Exception("Jumlah penarikan harus lebih dari 0");
        }
        if (jumlah > saldo) {
            throw new Exception("Saldo tidak mencukupi");
        }
        System.out.println("Penarikan berhasil. Sisa saldo: " + (saldo - jumlah));
    }

    public static void main(String[] args) {
        try {
            tarikSaldo(50000, 100000);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
```
### Penjelasan
1. throws Exception pada deklarasi method menandakan method tersebut dapat melemparkan checked exception ke pemanggilnya.

2. throw new Exception(...) digunakan untuk melempar objek exception beserta pesan yang akan terbaca oleh e.getMessage() di blok catch.

## Soal 5 - Praktik Ngoding (Multi-catch + Loop + finally)
### Hasil Praktik Multi-catch + Loop + finally
```
package PBO.Pertemuan_11.Soal;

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
```
### Output Console
```
Masukkan bilangan bulat a: 5
Masukkan bilangan bulat b: 2
Hasil 5 / 2 = 2
--- Proses pengecekan selesai ---
```

### Penjelasan
1. Alur finally + break: Saat pembagian berhasil, break akan keluar dari while (true), tetapi blok finally tetap dieksekusi terlebih dahulu sebelum loop benar-benar berakhir.

2. Pembersihan Scanner: Jika user memasukkan huruf pada a atau b, sc.nextLine() di blok catch (InputMismatchException) membersihkan input bermasalah sehingga iterasi berikutnya berjalan normal.