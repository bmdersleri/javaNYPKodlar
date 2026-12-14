record Ders(String kod, String ad, int kredi, int bosYer) {}

final class KatalogDeposu {
    static final String BASLIK = "kod;ad;kredi;bosYer";

    static String satiraCevir(Ders ders) {
        return ders.kod() + ";" + ders.ad() + ";" + ders.kredi() + ";" + ders.bosYer();
    }

    static Ders satirdanOku(String metin) {
        String[] a = metin.split(";", -1);
        if (a.length != 4 || a[0].isBlank() || a[1].isBlank()) {
            throw new IllegalArgumentException("Dört dolu alan bekleniyor.");
        }
        int kredi;
        int bosYer;
        try {
            kredi = Integer.parseInt(a[2]);
            bosYer = Integer.parseInt(a[3]);
        } catch (NumberFormatException hata) {
            throw new IllegalArgumentException("Kredi ve boş yer tamsayı olmalı.", hata);
        }
        if (kredi < 1 || bosYer < 0) { throw new IllegalArgumentException("Kredi veya boş yer aralık dışında."); }
        return new Ders(a[0], a[1], kredi, bosYer);
    }
}

public class KatalogBaslangici {
    public static void main(String[] args) {
        Ders ilk = new Ders("NYP103", "Veri Yapıları", 5, 3);
        String satir = KatalogDeposu.satiraCevir(ilk);
        System.out.println(satir);
        System.out.println("Eşit: " + ilk.equals(KatalogDeposu.satirdanOku(satir)));
    }
}
