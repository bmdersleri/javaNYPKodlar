// File: KayitOzetiBaslangic.java
// Görev 3 başlangıç iskeleti: dersler paralel dizilerde tutulur
public class KayitOzetiBaslangic {
    public static void main(String[] args) {
        // Aynı sıradaki ad ve kredi aynı derse aittir
        String[] dersAdlari = {"Veri Yapilari", "Ayrik Matematik", "Isletim Sistemleri"};
        int[] krediListesi = {4, 3, 4};

        System.out.println("=== Kayit Ozeti ===");
        for (int sira = 0; sira < dersAdlari.length; sira++) {
            System.out.println((sira + 1) + ". " + dersAdlari[sira]
                    + " (" + krediListesi[sira] + " kredi)");
        }
    }
}
