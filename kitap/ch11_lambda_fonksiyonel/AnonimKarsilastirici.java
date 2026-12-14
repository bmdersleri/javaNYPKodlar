import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class AnonimKarsilastirici {
    public static void main(String[] args) {
        List<Ders> dersler = new ArrayList<>(List.of(new Ders(3), new Ders(5)));
        Comparator<Ders> krediSirasi = new Comparator<Ders>() {
            @Override
            public int compare(Ders sol, Ders sag) {
                return Integer.compare(sag.getKredi(), sol.getKredi());
            }
        };
        dersler.sort(krediSirasi);
        System.out.println(dersler.getFirst().getKredi());
    }
}

final class Ders {
    private final int kredi;
    Ders(int kredi) { this.kredi = kredi; }
    int getKredi() { return kredi; }
}
