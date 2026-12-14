public class KatalogKarsilastirmasi {
    public static void main(String[] args) {
        Ders ileri = new KatalogDersi("BLM204");
        Ders giris = new KatalogDersi("BLM101");
        Ders ayniKod = new KatalogDersi("BLM101");
        System.out.println("İleri ders sonra: " + (ileri.compareTo(giris) > 0));
        System.out.println("Giriş dersi önce: " + (giris.compareTo(ileri) < 0));
        System.out.println("Aynı kod için sıfır: " + (giris.compareTo(ayniKod) == 0));
        System.out.println("Aynı kod için eşitlik: " + giris.equals(ayniKod));
    }
}

abstract class Ders implements Comparable<Ders> {
    private final String kod;
    protected Ders(String kod) { this.kod = kod; }
    public final int compareTo(Ders diger) {
        return kod.compareTo(diger.kod);
    }
    public final boolean equals(Object diger) {
        return diger instanceof Ders ders && kod.equals(ders.kod);
    }
    public final int hashCode() { return kod.hashCode(); }
}

final class KatalogDersi extends Ders {
    KatalogDersi(String kod) { super(kod); }
}
