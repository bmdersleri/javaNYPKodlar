import java.util.Arrays;
import java.util.Locale;

public class MetinTuzaklari {
    public static void main(String[] args) {
        String kod = "BLM101";
        String okunan = new StringBuilder("BLM").append(101).toString();
        // == referansı, equals içeriği karşılaştırır
        System.out.println("== : " + (kod == okunan) + ", equals: " + kod.equals(okunan));
        // İkinci argüman uzunluk değil, dışarıda kalan bitiş indisidir
        System.out.println("substring(3, 5) = " + kod.substring(3, 5));
        // split düzenli ifade alır: tek başına nokta her karakterle eşleşir
        System.out.println("split(\".\") uzunluğu = " + "3.50".split(".").length);
        System.out.println("split(\"\\\\.\") = " + Arrays.toString("3.50".split("\\.")));
        // Yerel ayar verilmezse sonuç makinenin ayarına bağlıdır
        System.out.println("ROOT: " + "bilgi".toUpperCase(Locale.ROOT)
                + ", tr-TR: " + "bilgi".toUpperCase(Locale.forLanguageTag("tr-TR")));
        // $"..." ya da f"..." yerine formatted
        String ad = "Hatice";
        int kredi = 24;
        System.out.println("%s bu dönem %d kredi aldı.".formatted(ad, kredi));
    }
}
