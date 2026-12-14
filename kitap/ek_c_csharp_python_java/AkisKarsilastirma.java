import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class AkisKarsilastirma {
    record Kayit(String ogrenci, String ders, int puan) {}

    public static void main(String[] args) {
        List<Kayit> kayitlar = List.of(
                new Kayit("Hatice", "BLM101", 85), new Kayit("Ahmet", "BLM101", 48),
                new Kayit("Yasemin", "MAT201", 92), new Kayit("Hatice", "MAT201", 71));

        // C#: Where(...).OrderByDescending(...).Select(...).ToList()
        List<String> gecenler = kayitlar.stream()
                .filter(k -> k.puan() >= 50)
                .sorted(Comparator.comparingInt(Kayit::puan).reversed())
                .map(Kayit::ogrenci)
                .toList();
        System.out.println("Geçenler: " + gecenler);

        // C#: GroupBy(k => k.Ders) ve her grubun Count()
        Map<String, Long> dersBasina = kayitlar.stream()
                .collect(Collectors.groupingBy(Kayit::ders, TreeMap::new, Collectors.counting()));
        System.out.println("Ders başına kayıt: " + dersBasina);

        // C#: First() boş sonuçta istisna fırlatır; findFirst Optional döndürür
        System.out.println("FIZ101 kaydı: " + kayitlar.stream()
                .filter(k -> k.ders().equals("FIZ101"))
                .findFirst());

        // LINQ sorgusu yeniden gezilebilir; akış yalnızca bir kez tüketilir
        Stream<Kayit> akis = kayitlar.stream();
        System.out.println("Kayıt sayısı: " + akis.count());
        try {
            akis.count();
        } catch (IllegalStateException hata) {
            System.out.println("İkinci son işlem: IllegalStateException");
        }
    }
}
