import java.util.Comparator;
import java.util.List;

public class LabEsitKredi {
    public static void main(String[] args) {
        List<Ders> dersler = List.of(new Ders("NYP103", 4),
                new Ders("NYP101", 4), new Ders("NYP102", 5));
        Comparator<Ders> siralama = Comparator.comparing(Ders::getKredi).reversed();
        System.out.println(dersler.stream().sorted(siralama).map(Ders::getKod).toList());
    }
}

final class Ders {
    private final String kod;
    private final int kredi;
    Ders(String kod, int kredi) { this.kod = kod; this.kredi = kredi; }
    String getKod() { return kod; }
    int getKredi() { return kredi; }
}
