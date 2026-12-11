package Pertemuan_08;

// Superclass
class Employee {
    String nama = "Karyawan UEU";
    int salary = 8000000;

    void infoGaji() {
        System.out.println("Nama: " + nama + " | Gaji Pokok: Rp " + salary);
    }
}

// Subclass tambahan 1
class Programmer extends Employee {
    int tunjanganCoding = 2500000;

    void infoProgrammer() {
        System.out.println("Role: Programmer | Tunjangan Coding: Rp " + tunjanganCoding);
    }
}

// Subclass tambahan 2
class Admin extends Employee {
    int tunjanganAdministrasi = 1500000;

    void infoAdmin() {
        System.out.println("Role: Admin | Tunjangan Admin: Rp " + tunjanganAdministrasi);
    }
}

// Class utama untuk menjalankan program
public class MainEmployee {
    public static void main(String[] args) {
        Programmer prog = new Programmer();
        prog.nama = "Azrina";
        prog.infoGaji();
        prog.infoProgrammer();

        System.out.println("--------------------------------");

        Admin adm = new Admin();
        adm.nama = "Raka";
        adm.infoGaji();
        adm.infoAdmin();
    }
}