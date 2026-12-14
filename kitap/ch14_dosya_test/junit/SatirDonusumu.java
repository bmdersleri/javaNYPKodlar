enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BA, BB, CB, FF }
record Ders(String kod, String ad, int kredi) {}
record TranskriptSatiri(Donem donem, Ders ders, HarfNotu harf) {}
final class TranskriptDeposu {
    static String satiraCevir(TranskriptSatiri s) {
        Ders d = s.ders();
        return s.donem() + ";" + d.kod() + ";" + d.ad() + ";" + d.kredi() + ";" + s.harf();
    }
    static TranskriptSatiri satirdanOku(String metin, int no) throws GecersizNotSatiriException {
        String[] a = metin.split(";", -1);
        if (a.length != 5 || a[1].isBlank() || a[2].isBlank()) {
            throw new GecersizNotSatiriException(no, "beş dolu alan bekleniyor", null);
        }
        try {
            int kredi = Integer.parseInt(a[3]);
            if (kredi < 1) { throw new IllegalArgumentException(); }
            return new TranskriptSatiri(Donem.valueOf(a[0]), new Ders(a[1], a[2], kredi), HarfNotu.valueOf(a[4]));
        } catch (IllegalArgumentException hata) {
            String neden = hata instanceof NumberFormatException ? "kredi tamsayı olmalı" : "dönem, kredi veya harf notu geçersiz";
            throw new GecersizNotSatiriException(no, neden, hata);
        }
    }
}
final class GecersizNotSatiriException extends Exception {
    GecersizNotSatiriException(int no, String neden, Throwable kaynak) { super("Satır " + no + ": " + neden, kaynak); }
}
public class SatirDonusumu {
    public static void main(String[] args) throws GecersizNotSatiriException {
        TranskriptSatiri ilk = new TranskriptSatiri(Donem.GUZ, new Ders("NYP101", "Yazılım", 4), HarfNotu.AA);
        String satir = TranskriptDeposu.satiraCevir(ilk);
        System.out.println(satir);
        System.out.println(ilk.equals(TranskriptDeposu.satirdanOku(satir, 2)));
    }
}
