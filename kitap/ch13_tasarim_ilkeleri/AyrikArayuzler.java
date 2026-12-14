import java.util.List;

interface KayitEdilebilir { String kod(); }
interface Notlandirilabilir { int puanHesapla(); }

record SinavDersi(String kod, int puan) implements KayitEdilebilir, Notlandirilabilir {
    public int puanHesapla() { return puan; }
}
record StajDersi(String kod) implements KayitEdilebilir {}

public class AyrikArayuzler {
    public static void main(String[] args) {
        SinavDersi yazilim = new SinavDersi("NYP101", 80);
        SinavDersi veri = new SinavDersi("NYP103", 90);
        List<KayitEdilebilir> kayitlar = List.of(yazilim, new StajDersi("STJ101"), veri);
        System.out.println("Kayıt sayısı: " + kayitlar.size());
        List<Notlandirilabilir> dersler = List.of(yazilim, veri);
        int toplam = 0;
        for (Notlandirilabilir ders : dersler) {
            int puan = ders.puanHesapla();
            toplam += puan;
            System.out.println("Puan: " + puan);
        }
        System.out.println("Ortalama: " + toplam / dersler.size());
    }
}
