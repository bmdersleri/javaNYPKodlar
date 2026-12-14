import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class FonksiyonelDonemKaydi {
    public static void main(String[] args) {
        List<Ders> katalog = List.of(
                new Ders("NYP104", "Tasarım", 4, 2),
                new Ders("NYP101", "Yazılım", 4, 0),
                new Ders("NYP103", "Veri Yapıları", 5, 3),
                new Ders("NYP102", "Algoritmalar", 3, 1),
                new Ders("NYP105", "Ağlar", 2, 0)
        );
        Set<String> kayitliKodlar = Set.of("NYP101", "NYP104", "NYP103");
        DonemKaydi kayit = new DonemKaydi(katalog, kayitliKodlar);
        Predicate<Ders> bosKontenjanli = ders -> ders.getBosYer() > 0;
        String acikKodlar = katalog.stream()
                .filter(bosKontenjanli)
                .map(Ders::getKod)
                .collect(Collectors.joining(", "));
        long acikDersSayisi = katalog.stream().filter(bosKontenjanli).count();

        Comparator<Ders> transkriptSirasi = Comparator.comparing(Ders::getKredi)
                .reversed()
                .thenComparing(Ders::getAd);
        List<Ders> transkript = kayit.getDersler().stream()
                .sorted(transkriptSirasi)
                .toList();
        int toplam = transkript.stream()
                .mapToInt(Ders::getKredi)
                .sum();
        String kodlar = transkript.stream()
                .map(Ders::getKod)
                .collect(Collectors.joining(", "));

        System.out.println("Boş yeri olan dersler: " + acikKodlar);
        System.out.println("Açık ders sayısı: " + acikDersSayisi);
        for (Ders ders : transkript) {
            System.out.println(ders.getKod() + " | " + ders.getAd() + " | " + ders.getKredi());
        }
        System.out.println("Toplam kredi: " + toplam);
        System.out.println("Transkript kodları: " + kodlar);
    }
}

final class DonemKaydi {
    private final List<Ders> dersler;

    DonemKaydi(List<Ders> katalog, Set<String> kayitliKodlar) {
        dersler = katalog.stream()
                .filter(ders -> kayitliKodlar.contains(ders.getKod()))
                .toList();
    }

    List<Ders> getDersler() { return dersler; }
}

final class Ders {
    private final String kod;
    private final String ad;
    private final int kredi;
    private final int bosYer;

    Ders(String kod, String ad, int kredi, int bosYer) {
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
        this.bosYer = bosYer;
    }

    String getKod() { return kod; }
    String getAd() { return ad; }
    int getKredi() { return kredi; }
    int getBosYer() { return bosYer; }
}
