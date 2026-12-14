import java.util.Arrays;

public class KatalogKarsilastirmasi {
    public static void main(String[] args) {
        Ders ileri = new KatalogDersi("BLM204", "Nesneye Yönelik Programlama");
        Ders giris = new KatalogDersi("BLM101", "Programlama");
        Ders ayniKod = new KatalogDersi("BLM101", "Programlamaya Giriş");
        System.out.println("İleri ders sonra: " + (ileri.compareTo(giris) > 0));
        System.out.println("Giriş dersi önce: " + (giris.compareTo(ileri) < 0));
        System.out.println("Aynı kod için sıfır: " + (giris.compareTo(ayniKod) == 0));
        System.out.println("Aynı kod için eşitlik: " + giris.equals(ayniKod));
        Ders[] dersler = {ileri, giris};
        Arrays.sort(dersler);
        for (Ders ders : dersler) {
            System.out.println(ders);
        }
    }
}

abstract class Ders implements Comparable<Ders> {
    private final String kod;
    private final String ad;

    protected Ders(String kod, String ad) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}") || ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Geçersiz katalog öğesi");
        }
        this.kod = kod;
        this.ad = ad;
    }

    @Override
    public final int compareTo(Ders diger) {
        return kod.compareTo(diger.kod);
    }

    @Override
    public final boolean equals(Object diger) {
        return diger instanceof Ders ders && kod.equals(ders.kod);
    }

    @Override
    public final int hashCode() {
        return kod.hashCode();
    }

    @Override
    public final String toString() {
        return kod + " | " + ad;
    }
}

final class KatalogDersi extends Ders {
    KatalogDersi(String kod, String ad) {
        super(kod, ad);
    }
}
