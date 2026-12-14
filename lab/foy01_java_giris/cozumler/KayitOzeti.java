// File: KayitOzeti.java
// Görev 3 tam çözümü: öğrenci adı, ders listesi, toplam ve ortalama kredi
import java.util.Locale;

public class KayitOzeti {

    // Kredileri toplayan yardımcı metot
    static int toplamKredi(int[] krediler) {
        int toplam = 0;
        for (int kredi : krediler) {
            toplam += kredi;
        }
        return toplam;
    }

    // Ortalamayı ondalıklı bölmeyle hesaplayan yardımcı metot
    static double ortalamaKredi(int[] krediler) {
        return (double) toplamKredi(krediler) / krediler.length;
    }

    public static void main(String[] args) {
        String[] dersAdlari = {"Veri Yapilari", "Ayrik Matematik", "Isletim Sistemleri"};
        int[] krediListesi = {4, 3, 4};

        System.out.println("=== Kayit Ozeti ===");

        // Argüman verilmezse varsayılan ad kullanılır
        String ogrenciAdi = "Misafir";
        if (args.length > 0) {
            ogrenciAdi = args[0];
        }
        System.out.println("Ogrenci: " + ogrenciAdi);

        for (int sira = 0; sira < dersAdlari.length; sira++) {
            System.out.println((sira + 1) + ". " + dersAdlari[sira]
                    + " (" + krediListesi[sira] + " kredi)");
        }

        String ortalamaMetni = String.format(Locale.of("tr", "TR"), "%.2f",
                ortalamaKredi(krediListesi));
        System.out.println("Toplam kredi: " + toplamKredi(krediListesi));
        System.out.println("Ortalama kredi: " + ortalamaMetni);
    }
}
