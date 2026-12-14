import java.util.List;
import java.util.stream.Collectors;

public class AkisAsamalari {
    public static void main(String[] args) {
        List<Ders> katalog = List.of(
                new Ders("NYP104", 4, 2), new Ders("NYP102", 5, 0),
                new Ders("NYP101", 3, 1), new Ders("NYP105", 2, 0),
                new Ders("NYP103", 4, 3));
        List<String> kodlar = katalog.stream()
                .filter(ders -> ders.getBosYer() > 0)
                .map(Ders::getKod)
                .sorted()
                .collect(Collectors.toList());
        System.out.println(kodlar);
        System.out.println("Katalog boyutu: " + katalog.size());
    }
}
final class Ders {
    private final String kod;
    private final int kredi;
    private final int bosYer;
    Ders(String kod, int kredi, int bosYer) {
        this.kod = kod;
        this.kredi = kredi;
        this.bosYer = bosYer;
    }
    String getKod() { return kod; }
    int getBosYer() { return bosYer; }
}
