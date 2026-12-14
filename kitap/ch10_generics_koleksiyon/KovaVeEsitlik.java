import java.util.*;
public class KovaVeEsitlik {
    public static void main(String[] args) {
        Set<EksikDers> eksik = new HashSet<>(List.of(new EksikDers("NYP101"), new EksikDers("NYP101")));
        System.out.println("Kimlik eşitliği ile boyut: " + eksik.size());
        Set<Ders> dersler = new HashSet<>(List.of(new Ders("NYP101"), new Ders("NYP101")));
        System.out.println("Kod eşitliği ile boyut: " + dersler.size());
        Map<Ders, Integer> kontenjan = new HashMap<>();
        kontenjan.put(new Ders("NYP101"), 30);
        System.out.println("Eşit anahtarla bulunan: " + kontenjan.get(new Ders("NYP101")));
        Set<Ders> cakisma = new HashSet<>(List.of(new Ders("Aa"), new Ders("BB")));
        System.out.println("Hash aynı mı? " + ("Aa".hashCode() == "BB".hashCode()));
        System.out.println("Çakışan farklı dersler: " + cakisma.size());
    }
}
final class EksikDers {
    private final String kod;
    EksikDers(String kod) { this.kod = kod; }
}
final class Ders {
    private final String kod;
    Ders(String kod) { this.kod = kod; }
    @Override public boolean equals(Object diger) { return diger instanceof Ders && kod.equals(((Ders) diger).kod); }
    @Override public int hashCode() {
        return kod.hashCode();
    }
}
