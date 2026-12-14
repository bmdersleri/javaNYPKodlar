public class KartIcinTurDenetimi {
    static void kartYaz(Kisi kisi) {
        if (kisi instanceof Ogrenci ogrenci) {
            System.out.println("Öğrenci kartı: " + ogrenci.getOgrenciNo());
        } else {
            System.out.println("Öğrenci kartı düzenlenmedi.");
        }
    }
    public static void main(String[] args) {
        Kisi kisi = new Ogrenci("20240001");
        System.out.println("Açık dönüşüm: " + ((Ogrenci) kisi).getOgrenciNo());
        kartYaz(kisi);
        Kisi uye = new OgretimUyesi();
        kartYaz(uye);
        try {
            System.out.println(((Ogrenci) uye).getOgrenciNo());
        } catch (ClassCastException hata) {
            System.out.println("Geçersiz dönüşüm: " + hata.getClass().getSimpleName());
        }
        kartYaz(null);
    }
}
class Kisi {}
final class Ogrenci extends Kisi {
    private final String ogrenciNo;
    Ogrenci(String ogrenciNo) { this.ogrenciNo = ogrenciNo; }
    String getOgrenciNo() { return ogrenciNo; }
}
final class OgretimUyesi extends Kisi {}
