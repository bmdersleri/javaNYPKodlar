import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class LabSecmeliDersOnerisi {
    public static void main(String[] args) {
        Set<String> alinan = new TreeSet<>(List.of("NYP101", "NYP203"));
        List<Ders> katalog = List.of(
                new Ders("NYP204", 4, Set.of("NYP101")),
                new Ders("NYP201", 4, Set.of()),
                new Ders("NYP202", 5, Set.of("NYP110")),
                new Ders("NYP203", 3, Set.of("NYP101")),
                new Ders("NYP205", 5, Set.of("NYP101", "NYP203")));
        Predicate<Ders> onkosullariTamam =
                ders -> alinan.containsAll(ders.getOnkosullar());
        Predicate<Ders> alinmamis = ders -> !alinan.contains(ders.getKod());
        Predicate<Ders> onerilebilir = onkosullariTamam.and(alinmamis);
        Comparator<Ders> oncelik = Comparator.comparing(Ders::getKredi)
                .reversed()
                .thenComparing(Ders::getKod);
        String rapor = katalog.stream()
                .filter(onerilebilir)
                .sorted(oncelik)
                .map(Ders::getKod)
                .collect(Collectors.joining(", "));
        long sayi = katalog.stream().filter(onerilebilir).count();
        System.out.println("Alınan: " + alinan);
        System.out.println("Katalog: " + katalog.size());
        System.out.println("Öneriler: " + rapor);
        System.out.println("Öneri sayısı: " + sayi);
    }
}

final class Ders {
    private final String kod;
    private final int kredi;
    private final Set<String> onkosullar;

    Ders(String kod, int kredi, Set<String> onkosullar) {
        this.kod = kod;
        this.kredi = kredi;
        this.onkosullar = Set.copyOf(onkosullar);
    }

    String getKod() { return kod; }
    int getKredi() { return kredi; }
    Set<String> getOnkosullar() { return onkosullar; }
}
