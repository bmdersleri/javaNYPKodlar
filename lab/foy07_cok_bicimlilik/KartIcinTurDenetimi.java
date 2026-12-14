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
        Ogrenci ogrenci = (Ogrenci) kisi;
        System.out.println("Açık dönüşüm: " + ogrenci.getOgrenciNo());
        kartYaz(kisi);

        Kisi uye = new OgretimUyesi();
        kartYaz(uye);
        try {
            Ogrenci yanlis = (Ogrenci) uye;
            System.out.println(yanlis.getOgrenciNo());
        } catch (ClassCastException hata) {
            System.out.println("Geçersiz dönüşüm: " + hata.getClass().getSimpleName());
        }
        kartYaz(null);
    }
}

class Kisi {
}

final class Ogrenci extends Kisi {
    private final String ogrenciNo;

    Ogrenci(String ogrenciNo) {
        this.ogrenciNo = ogrenciNo;
    }

    String getOgrenciNo() {
        return ogrenciNo;
    }
}

final class OgretimUyesi extends Kisi {
}
