// File: BolumUygulamasi.java
// Bölüm 1 bütünleşik örneği: JVM bilgisi, bayt kodu sürümü, main ve ders kredisi hesabı
import java.util.Locale;

public class BolumUygulamasi {

    // Kredi dizisindeki değerleri toplayıp toplam krediyi döndüren yardımcı metot
    static int toplamKrediHesapla(int[] krediListesi) {
        int toplamKredi = 0;
        for (int kredi : krediListesi) {
            toplamKredi += kredi;
        }
        return toplamKredi;
    }

    // JVM programı bu metodu çağırarak başlatır
    public static void main(String[] args) {
        // JVM ve bayt kodu bilgisi çalışma anında okunur
        int javaAnaSurum = Runtime.version().feature();
        String baytKoduSurumu = System.getProperty("java.class.version");
        String sinifAdi = BolumUygulamasi.class.getSimpleName();

        System.out.println("=== Universite Ders Kayit Sistemi ===");
        System.out.println("Calisan sinif        : " + sinifAdi);
        System.out.println("JVM ana surumu       : " + javaAnaSurum);
        System.out.println("Bayt kodu ust siniri : " + baytKoduSurumu);
        System.out.println("Arguman sayisi       : " + args.length);

        // Ders adları ve kredileri paralel dizilerde tutulur
        String[] dersAdlari = {
            "Veri Yapilari",
            "Nesneye Yonelik Programlama",
            "Ayrik Matematik",
            "Isletim Sistemleri"
        };
        int[] krediListesi = {4, 4, 3, 4};

        // Her dersin sırası, adı ve kredisi listelenir
        for (int sira = 0; sira < dersAdlari.length; sira++) {
            System.out.println((sira + 1) + ". " + dersAdlari[sira]
                    + " (" + krediListesi[sira] + " kredi)");
        }

        // Toplam ve ortalama kredi hesaplanır, ortalama Türkçe yerel ayarla biçimlendirilir
        int toplamKredi = toplamKrediHesapla(krediListesi);
        double ortalamaKredi = (double) toplamKredi / krediListesi.length;
        String ortalamaMetni = String.format(Locale.of("tr", "TR"), "%.2f", ortalamaKredi);

        System.out.println("Toplam kredi         : " + toplamKredi);
        System.out.println("Ortalama kredi       : " + ortalamaMetni);
    }
}
