import java.util.HashSet;

public class DersKarmaSozlesmesi {
    public static void main(String[] args) {
        EksikDers ilk = new EksikDers("BLM101"), ikinci = new EksikDers("BLM101");
        System.out.println("Eksik sürümde mantıksal eşitlik: " + ilk.equals(ikinci));
        Ders asil = new Ders("BLM101"), kopya = new Ders("BLM101");
        HashSet<Ders> duzgun = new HashSet<>();
        duzgun.add(asil);
        duzgun.add(kopya);
        System.out.println("Aynı nesne: " + (asil == kopya));
        System.out.println("Eşit ders: " + asil.equals(kopya));
        System.out.println("Karma değerleri eşit: " + (asil.hashCode() == kopya.hashCode()));
        System.out.println("Düzeltilmiş küme boyutu: " + duzgun.size());
        System.out.println("Eşit bir kod içeriliyor: " + duzgun.contains(new Ders("BLM101")));
    }
}
final class EksikDers {
    private final String kod;
    EksikDers(String kod) { this.kod = kod; }
    @Override public boolean equals(Object diger) {
        return diger instanceof EksikDers ders && kod.equals(ders.kod);
    }
}
final class Ders {
    private final String kod;
    Ders(String kod) { this.kod = kod; }
    @Override public boolean equals(Object diger) {
        return diger instanceof Ders ders && kod.equals(ders.kod);
    }
    @Override public int hashCode() { return kod.hashCode(); }
}
