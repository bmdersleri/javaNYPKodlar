import java.util.Arrays;

public class DonemKayitOzeti {
    static void kayitlariYaz(Ders[] dersler) {
        int toplamKredi = 0, toplamUcret = 0;
        for (Ders ders : dersler) {
            int kredi = ders.krediHesapla(), ucret = ders.ucretHesapla();
            toplamKredi += kredi;
            toplamUcret += ucret;
            System.out.println(ders + " | " + kredi + " kredi, " + ucret + " TL");
        }
        System.out.println("Dönem toplamı: " + toplamKredi + " kredi, " + toplamUcret + " TL");
    }
    public static void main(String[] args) {
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", "K101", "20240001");
        System.out.println(((Kisi) hatice).tanitim());
        Ders zorunlu = new ZorunluDers("BLM101", "Programlama", 4);
        Ders secmeli = new SecmeliDers("BLM205", "Bilgi Görselleştirme", 3);
        Ders lab = new LaboratuvarliDers("BLM204", "Nesneye Yönelik Programlama", 2);
        System.out.println("Zorunlu ders eklendi: " + hatice.dersEkle(zorunlu));
        System.out.println("Seçmeli ders eklendi: " + hatice.dersEkle(secmeli));
        System.out.println("Laboratuvarlı ders eklendi: " + hatice.dersEkle(lab));
        Ders tekrar = new SecmeliDers("BLM101", "Programlama", 4);
        System.out.println("Aynı kod yeniden eklendi: " + hatice.dersEkle(tekrar));
        Ders[] rapor = hatice.getKayitlar();
        rapor[0] = tekrar;
        System.out.println("Rapor ilk ücreti: " + rapor[0].ucretHesapla() + " TL");
        System.out.println("Asıl kaydın ilk ücreti: " + hatice.getKayitlar()[0].ucretHesapla() + " TL");
        kayitlariYaz(hatice.getKayitlar());
        Ders taslak = new Ders("BLM000", "Türü belirlenmemiş ders", 3);
        System.out.println("Varsayılan katalog sonucu: " + taslak.krediHesapla()
                + " kredi, " + taslak.ucretHesapla() + " TL");
    }
}
class Kisi {
    private final String ad, kimlikKodu;
    Kisi(String ad, String kimlikKodu) {
        if (ad == null || ad.isBlank() || kimlikKodu == null || !kimlikKodu.matches("K[0-9]{3}"))
            throw new IllegalArgumentException("Geçersiz kişi bilgisi");
        this.ad = ad;
        this.kimlikKodu = kimlikKodu;
    }
    protected final String kimlikEtiketi() { return kimlikKodu + " | " + ad; }
    public String tanitim() { return kimlikEtiketi(); }
}
final class Ogrenci extends Kisi {
    private static final int AZAMI_KREDI = 18;
    private final String ogrenciNo;
    private final Ders[] kayitlar = new Ders[4];
    private int dersSayisi;
    Ogrenci(String ad, String kimlikKodu, String ogrenciNo) {
        super(ad, kimlikKodu);
        if (ogrenciNo == null || !ogrenciNo.matches("[0-9]{8}"))
            throw new IllegalArgumentException("Geçersiz öğrenci numarası");
        this.ogrenciNo = ogrenciNo;
    }
    public boolean dersEkle(Ders ders) {
        if (ders == null) throw new IllegalArgumentException("Eklenecek ders gerekli");
        if (dersSayisi == kayitlar.length) return false;
        int kredi = ders.krediHesapla();
        for (int i = 0; i < dersSayisi; i++) {
            if (kayitlar[i].equals(ders)) return false;
            kredi += kayitlar[i].krediHesapla();
        }
        if (kredi > AZAMI_KREDI) return false;
        kayitlar[dersSayisi++] = ders;
        return true;
    }
    public Ders[] getKayitlar() { return Arrays.copyOf(kayitlar, dersSayisi); }
    @Override public String tanitim() { return super.tanitim() + " | öğrenci no: " + ogrenciNo; }
}
class Ders {
    private final String kod, ad;
    private final int kredi;
    Ders(String kod, String ad, int kredi) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}") || ad == null || ad.isBlank() || kredi < 1 || kredi > 12)
            throw new IllegalArgumentException("Geçersiz ders bilgisi");
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
    }
    public int krediHesapla() { return kredi; }
    public int ucretHesapla() { return 0; }
    @Override public final String toString() { return kod + " | " + ad; }
    @Override public final boolean equals(Object diger) { return diger instanceof Ders ders && kod.equals(ders.kod); }
    @Override public final int hashCode() { return kod.hashCode(); }
}
final class ZorunluDers extends Ders {
    ZorunluDers(String kod, String ad, int kredi) { super(kod, ad, kredi); }
}
final class SecmeliDers extends Ders {
    SecmeliDers(String kod, String ad, int kredi) { super(kod, ad, kredi); }
    @Override public int ucretHesapla() { return 100 * krediHesapla(); }
}
final class LaboratuvarliDers extends Ders {
    LaboratuvarliDers(String kod, String ad, int kredi) { super(kod, ad, kredi); }
    @Override public int krediHesapla() { return super.krediHesapla() + 1; }
    @Override public int ucretHesapla() { return 200; }
}
