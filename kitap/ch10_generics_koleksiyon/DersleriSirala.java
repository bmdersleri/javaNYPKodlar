import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
public class DersleriSirala {
    public static void main(String[] args) {
        List<Ders> liste = new ArrayList<>(List.of(new Ders("NYP104", "Tasarım", 4),
                new Ders("NYP101", "Yazılım", 4), new Ders("NYP102", "Algoritmalar", 5)));
        liste.sort(Comparator.naturalOrder());
        System.out.println("Doğal sıra: " + liste);
        Comparator<Ders> kredi = new KrediyeGoreAzalan();
        liste.sort(kredi);
        System.out.println("Kredi sırası: " + liste);
        liste.sort(kredi.thenComparing(new AdaGore()));
        System.out.println("Kredi, ardından ad: " + liste);
    }
}
final class KrediyeGoreAzalan implements Comparator<Ders> {
    @Override public int compare(Ders sol, Ders sag) { return Integer.compare(sag.getKredi(), sol.getKredi()); }
}
final class AdaGore implements Comparator<Ders> {
    @Override public int compare(Ders sol, Ders sag) { return sol.getAd().compareTo(sag.getAd()); }
}
final class Ders implements Comparable<Ders> {
    private final String kod, ad;
    private final int kredi;
    Ders(String kod, String ad, int kredi) {
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
    }
    String getKod() { return kod; }
    String getAd() { return ad; }
    int getKredi() { return kredi; }
    @Override public int compareTo(Ders diger) { return kod.compareTo(diger.kod); }
    @Override public boolean equals(Object diger) { return diger instanceof Ders && kod.equals(((Ders) diger).kod); }
    @Override public int hashCode() { return kod.hashCode(); }
    @Override public String toString() { return kod; }
}
