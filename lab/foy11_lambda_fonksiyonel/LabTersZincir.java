import java.util.Comparator;
import java.util.List;

public class LabTersZincir {
    public static void main(String[] args) {
        List<Ders> katalog = List.of(new Ders("NYP104", 4),
                new Ders("NYP101", 4), new Ders("NYP102", 5));
        Comparator<Ders> sira = Comparator.comparing(Ders::getKredi)
                .thenComparing(Ders::getKod).reversed();
        System.out.println(katalog.stream().sorted(sira).map(Ders::getKod).toList());
    }
}

final class Ders {
    private final String kod;
    private final int kredi;
    Ders(String kod, int kredi) { this.kod = kod; this.kredi = kredi; }
    String getKod() { return kod; }
    int getKredi() { return kredi; }
}
