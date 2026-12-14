import java.util.Arrays;
public class IstisnaliDonemKaydi {
    public static void main(String[] args) {
        DonemKaydi kayit = new DonemKaydi("20240001", 3, 10);
        KayitMasasi masa = new KayitMasasi(kayit);
        Ders[] adaylar = {new KatalogDersi("BLM205", 3), new KatalogDersi("BLM101", 4),
                new KatalogDersi("BLM101", 4), new KatalogDersi("MAT201", 4),
                new LaboratuvarliDers("BLM204", 2), new KatalogDersi("BLM110", 1)};
        for (Ders aday : adaylar) { masa.basvuruIsle(aday); }
        System.out.println("Bekleme listesi: " + masa.bekleyenleriYaz());
        System.out.println("Son kayıt: " + kayit.durum());
    }
}
final class KayitMasasi {
    private final DonemKaydi kayit;
    private final String[] bekleyenler = new String[4];
    private int bekleyenSayisi;
    KayitMasasi(DonemKaydi kayit) { this.kayit = kayit; }
    void basvuruIsle(Ders aday) {
        String onceki = kayit.durum();
        try {
            kayit.dersEkle(aday);
            System.out.println(aday.getKod() + " kabul edildi.");
            return;
        } catch (KontenjanDoluException hata) {
            String kod = hata.getDersKodu();
            if (bekleyenSayisi < bekleyenler.length) { bekleyenler[bekleyenSayisi++] = kod; }
            System.out.println(kod + ": " + hata.getMessage() + ". Bekleyenler: " + bekleyenleriYaz());
        } catch (KayitReddiException hata) {
            System.out.println(hata.getDersKodu() + ": " + hata.getMessage());
        }
        System.out.println("Ret sonrası kayıt aynı: " + onceki.equals(kayit.durum()));
    }
    String bekleyenleriYaz() { return Arrays.toString(Arrays.copyOf(bekleyenler, bekleyenSayisi)); }
}
final class DonemKaydi {
    private final String ogrenciNo;
    private final Ders[] dersler;
    private final int krediSiniri;
    private int dersSayisi;
    DonemKaydi(String ogrenciNo, int kontenjan, int krediSiniri) {
        if (ogrenciNo == null || !ogrenciNo.matches("[0-9]{8}") || kontenjan < 1 || krediSiniri < 1)
            throw new IllegalArgumentException("Geçersiz dönem kaydı");
        this.ogrenciNo = ogrenciNo;
        this.dersler = new Ders[kontenjan];
        this.krediSiniri = krediSiniri;
    }
    void dersEkle(Ders ders) throws KayitReddiException {
        if (ders == null) { throw new IllegalArgumentException("Eklenecek ders gerekli"); }
        if (dersSayisi == dersler.length) { throw new KontenjanDoluException(ders.getKod(), dersler.length); }
        for (int i = 0; i < dersSayisi; i++) {
            if (dersler[i].getKod().equals(ders.getKod())) { throw new YinelenenDersException(ders.getKod()); }
        }
        int mevcut = toplamKredi();
        int istenen = ders.krediHesapla();
        if (istenen > krediSiniri - mevcut) { throw new KrediSiniriAsildiException(ders.getKod(), mevcut, istenen, krediSiniri); }
        dersler[dersSayisi++] = ders;
    }
    private int toplamKredi() {
        int toplam = 0;
        for (int i = 0; i < dersSayisi; i++) { toplam += dersler[i].krediHesapla(); }
        return toplam;
    }
    String durum() {
        StringBuilder kodlar = new StringBuilder();
        for (int i = 0; i < dersSayisi; i++) { kodlar.append(i == 0 ? "" : ", ").append(dersler[i].getKod()); }
        return ogrenciNo + " — [" + kodlar + "], " + toplamKredi() + " kredi";
    }
}
abstract class Ders {
    private final String kod;
    private final int kredi;
    protected Ders(String kod, int kredi) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}") || kredi < 1 || kredi > 12)
            throw new IllegalArgumentException("Geçersiz ders kodu veya kredi");
        this.kod = kod;
        this.kredi = kredi;
    }
    public final String getKod() { return kod; }
    public int krediHesapla() { return kredi; }
}
final class KatalogDersi extends Ders { KatalogDersi(String kod, int kredi) { super(kod, kredi); } }
final class LaboratuvarliDers extends Ders {
    LaboratuvarliDers(String kod, int kredi) { super(kod, kredi); }
    @Override public int krediHesapla() { return super.krediHesapla() + 1; }
}
class KayitReddiException extends Exception {
    private final String dersKodu;
    protected KayitReddiException(String dersKodu, String ileti) { super(ileti); this.dersKodu = dersKodu; }
    public final String getDersKodu() { return dersKodu; }
}
final class KontenjanDoluException extends KayitReddiException {
    KontenjanDoluException(String kod, int kontenjan) { super(kod, kontenjan + " derslik kontenjan dolu"); }
}
final class KrediSiniriAsildiException extends KayitReddiException {
    KrediSiniriAsildiException(String kod, int mevcutKredi, int istenenKredi, int sinir) { super(kod, istenenKredi + " kredi isteniyor, " + (sinir - mevcutKredi) + " kredi kaldı"); }
}
final class YinelenenDersException extends KayitReddiException {
    YinelenenDersException(String kod) { super(kod, "Zaten kayıtlı, istek yok sayıldı."); }
}
