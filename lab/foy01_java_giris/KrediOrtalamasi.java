// File: KrediOrtalamasi.java
// Aynı ortalamanın üç farklı yazımı
import java.util.Locale;

public class KrediOrtalamasi {
    public static void main(String[] args) {
        int toplamKredi = 4 + 4 + 3;
        int dersSayisi = 3;

        // İki int değerin bölümü
        System.out.println("Tamsayi bolmesi : " + toplamKredi / dersSayisi);

        // Bölmeden önce double türüne çevirme
        double ortalama = (double) toplamKredi / dersSayisi;
        System.out.println("Ondalikli bolme : " + ortalama);

        // Türkçe yerel ayarla iki basamak
        String metin = String.format(Locale.of("tr", "TR"), "%.2f", ortalama);
        System.out.println("Bicimli (tr)    : " + metin);
    }
}
