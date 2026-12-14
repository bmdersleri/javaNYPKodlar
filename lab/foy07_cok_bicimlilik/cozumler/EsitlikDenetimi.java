import java.util.HashSet;
import java.util.List;

public class EsitlikDenetimi {
    public static void main(String[] args) {
        Ders ilk = new Ders("BLM101"), ikinci = new Ders("BLM101");
        Ders ucuncu = new Ders("BLM101"), farkli = new Ders("BLM204");
        System.out.println("Yansıma: " + ilk.equals(ilk));
        System.out.println("Simetri: " + (ilk.equals(ikinci) && ikinci.equals(ilk)));
        System.out.println("Geçişlilik: " + (ilk.equals(ikinci) && ikinci.equals(ucuncu) && ilk.equals(ucuncu)));
        System.out.println("Tekrar: " + ilk.equals(ikinci));
        System.out.println("Farklı kod: " + ilk.equals(farkli));
        System.out.println("Boş referans: " + ilk.equals(null));
        System.out.println("Farklı tür: " + ilk.equals("BLM101"));
        Ders a = new Ders("Aa"), b = new Ders("BB");
        System.out.println("Aynı karma, eşitlik: " + (a.hashCode() == b.hashCode()) + ", " + a.equals(b));
        EksikDers x = new EksikDers("BLM101", 1), y = new EksikDers("BLM101", 2);
        HashSet<EksikDers> kume = new HashSet<>();
        kume.add(x);
        kume.add(y);
        System.out.println("Hatalı politika, listede var: " + List.of(x).contains(y));
        System.out.println("Hatalı politika, küme boyutu: " + kume.size());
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
final class EksikDers {
    private final String kod;
    private final int sinamaKarmasi;
    EksikDers(String kod, int sinamaKarmasi) {
        this.kod = kod;
        this.sinamaKarmasi = sinamaKarmasi;
    }
    @Override public boolean equals(Object diger) {
        return diger instanceof EksikDers ders && kod.equals(ders.kod);
    }
    @Override public int hashCode() { return sinamaKarmasi; }
}
