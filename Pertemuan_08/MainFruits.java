package Pertemuan_08;

// Superclass
class Fruits {
    String namaBuah;
    String rasa;

    void infoBuah() {
        System.out.println("Buah: " + namaBuah + " | Rasa: " + rasa);
    }
}

// Subclass 1
class Apel extends Fruits {
    String asalDaerah = "Malang";

    void infoApel() {
        System.out.println("Asal Apel: " + asalDaerah);
    }
}

// Subclass 2
class Mangga extends Fruits {
    String tingkatKematangan = "Matang Sempurna";

    void infoMangga() {
        System.out.println("Kematangan Mangga: " + tingkatKematangan);
    }
}

public class MainFruits {
    public static void main(String[] args) {
        Apel apel1 = new Apel();
        apel1.namaBuah = "Apel Fuji";
        apel1.rasa = "Manis Segar";
        apel1.infoBuah();
        apel1.infoApel();

        System.out.println("--------------------------------");

        Mangga mangga1 = new Mangga();
        mangga1.namaBuah = "Mangga Harumanis";
        mangga1.rasa = "Manis";
        mangga1.infoBuah();
        mangga1.infoMangga();
    }
}
