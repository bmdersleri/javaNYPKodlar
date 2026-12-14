import java.util.Arrays;
public class SoyutDonemKaydi {
    static void raporYaz(Ders[] dersler) {
        Arrays.sort(dersler);
        int toplamKredi = 0;
        int toplamUcret = 0;
        for (Ders ders : dersler) {
            int kredi = ders.krediHesapla();
            int ucret = ders.ucretHesapla();
            toplamKredi += kredi;
            toplamUcret += ucret;
            System.out.println(ders + ": " + kredi + " kredi, " + ucret + " TL");
        }
        System.out.println("Toplam: " + toplamKredi + " kredi, " + toplamUcret + " TL");
    }
    public static void main(String[] args) {
        DonemKaydi kayit = new DonemKaydi("20240001", 3, 10);
        Ders secmeli = new SecmeliDers("BLM205", "Bilgi Görselleştirme", 3);
        Ders zorunlu = new ZorunluDers("BLM101", "Programlama", 4);
        Ders lab = new LaboratuvarliDers("BLM204", "Nesneye Yönelik Programlama", 2);
        Ders fazla = new SecmeliDers("MAT201", "Ayrık Matematik", 4);
        System.out.println("Öğrenci numarası: " + kayit.getOgrenciNo());
        System.out.println("Seçmeli kabul: " + kayit.dersEkle(secmeli));
        System.out.println("Zorunlu kabul: " + kayit.dersEkle(zorunlu));
        System.out.println("Aynı kod yeniden eklendi: "
                + kayit.dersEkle(new SecmeliDers("BLM101", "Programlama", 4)));
        System.out.println("Kredi sınırını aşan kayıt: " + kayit.dersEkle(fazla));
        System.out.println("Laboratuvar kabul: " + kayit.dersEkle(lab));
        System.out.println("Kontenjan dolduktan sonra: "
                + kayit.dersEkle(new ZorunluDers("BLM110", "Sayısal İlkeler", 1)));
        raporYaz(kayit.getDersler());
        System.out.println("Başvuru listesinin ilk dersi: " + kayit.getDersler()[0]);
    }
}
abstract class Ders implements Comparable<Ders> {
    private final String kod;
    private final String ad;
    private final int kredi;
    protected Ders(String kod, String ad, int kredi) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}")
                || ad == null || ad.isBlank() || kredi < 1 || kredi > 12) {
            throw new IllegalArgumentException("Geçersiz ders bilgisi");
        }
        this.kod = kod;
        this.ad = ad;
        this.kredi = kredi;
    }
    public int krediHesapla() { return kredi; }
    public abstract int ucretHesapla();
    public final int compareTo(Ders diger) { return kod.compareTo(diger.kod); }
    public final boolean equals(Object diger) {
        return diger instanceof Ders ders && kod.equals(ders.kod);
    }
    public final int hashCode() { return kod.hashCode(); }
    public final String toString() { return kod + " | " + ad; }
}
final class ZorunluDers extends Ders {
    ZorunluDers(String kod, String ad, int kredi) { super(kod, ad, kredi); }
    public int ucretHesapla() { return 0; }
}
final class SecmeliDers extends Ders {
    SecmeliDers(String kod, String ad, int kredi) { super(kod, ad, kredi); }
    public int ucretHesapla() { return 100 * krediHesapla(); }
}
final class LaboratuvarliDers extends Ders {
    LaboratuvarliDers(String kod, String ad, int kredi) { super(kod, ad, kredi); }
    public int krediHesapla() { return super.krediHesapla() + 1; }
    public int ucretHesapla() { return 200; }
}
final class DonemKaydi {
    private final String ogrenciNo;
    private final Ders[] dersler;
    private final int krediSiniri;
    private int dersSayisi;
    DonemKaydi(String ogrenciNo, int kontenjan, int krediSiniri) {
        if (ogrenciNo == null || !ogrenciNo.matches("[0-9]{8}") || kontenjan < 1 || krediSiniri < 1) {
            throw new IllegalArgumentException("Geçersiz dönem kaydı");
        }
        this.ogrenciNo = ogrenciNo;
        this.dersler = new Ders[kontenjan];
        this.krediSiniri = krediSiniri;
    }
    String getOgrenciNo() { return ogrenciNo; }
    boolean dersEkle(Ders ders) {
        if (ders == null) throw new IllegalArgumentException("Eklenecek ders gerekli");
        if (dersSayisi == dersler.length) return false;
        int toplam = ders.krediHesapla();
        for (int i = 0; i < dersSayisi; i++) {
            if (dersler[i].equals(ders)) return false;
            toplam += dersler[i].krediHesapla();
        }
        if (toplam > krediSiniri) return false;
        dersler[dersSayisi++] = ders;
        return true;
    }
    Ders[] getDersler() { return Arrays.copyOf(dersler, dersSayisi); }
}
