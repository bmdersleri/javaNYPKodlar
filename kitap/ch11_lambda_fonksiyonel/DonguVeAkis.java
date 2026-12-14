import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class DonguVeAkis {
    public static void main(String[] args) {
        List<Ders> katalog = List.of(new Ders("NYP101", 3, 2),
                new Ders("NYP102", 5, 0), new Ders("NYP103", 4, 1));
        Comparator<Ders> yuksekKredi = Comparator.comparing(Ders::getKredi).reversed();
        List<Ders> secilen = new ArrayList<>();
        for (Ders ders : katalog) {
            if (ders.getBosYer() > 0) { secilen.add(ders); }
        }
        secilen.sort(yuksekKredi);
        List<String> kodlar = new ArrayList<>();
        for (Ders ders : secilen) { kodlar.add(ders.getKod()); }
        System.out.println(kodlar);
        System.out.println(katalog.stream().filter(ders -> ders.getBosYer() > 0)
                .sorted(yuksekKredi).map(Ders::getKod).toList());
    }
}
final class Ders {
    private final String kod;
    private final int kredi;
    private final int bosYer;
    Ders(String kod, int kredi, int bosYer) { this.kod = kod; this.kredi = kredi; this.bosYer = bosYer; }
    String getKod() { return kod; }
    int getKredi() { return kredi; }
    int getBosYer() { return bosYer; }
}
