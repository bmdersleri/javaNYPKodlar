import java.util.*;
public class KumeVeAnahtarTahmini {
    public static void main(String[] args) {
        Ders ilk = new Ders("NYP101", 3);
        Ders ikinci = new Ders("NYP102", 3);
        Set<Ders> kodKumesi = new HashSet<>(List.of(ilk, ikinci));
        Set<Ders> krediKumesi = new TreeSet<>(new KrediyeGore());
        krediKumesi.add(ilk);
        System.out.println("Farklı kodlu ders eklendi: " + krediKumesi.add(ikinci));
        System.out.println("Kredi kümesi boyutu: " + krediKumesi.size());
        System.out.println("Kod kümesi boyutu: " + kodKumesi.size());
        Map<Ders, String> rapor = new TreeMap<>(new KrediyeGore());
        rapor.put(ilk, "İlk kayıt");
        System.out.println("Önceki değer: " + rapor.put(ikinci, "İkinci kayıt"));
        System.out.println("Anahtar sayısı: " + rapor.size());
    }
}
final class KrediyeGore implements Comparator<Ders> {
    @Override public int compare(Ders sol, Ders sag) { return Integer.compare(sol.getKredi(), sag.getKredi()); }
}
final class Ders {
    private final String kod;
    private final int kredi;
    Ders(String kod, int kredi) {
        this.kod = kod;
        this.kredi = kredi;
    }
    int getKredi() { return kredi; }
    @Override public boolean equals(Object diger) { return diger instanceof Ders && kod.equals(((Ders) diger).kod); }
    @Override public int hashCode() { return kod.hashCode(); }
}
