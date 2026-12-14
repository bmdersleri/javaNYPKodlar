public class LabSayacKaydi {
    public static void main(String[] args) {
        new Ogrenci("K101", 2);
        try {
            new Ogrenci("K104", 0);
        } catch (IllegalArgumentException hata) {
            System.out.println("Reddedildi: " + hata.getMessage());
        }
        Ogrenci ahmet = new Ogrenci("K102", 1);
        System.out.println("Son numara: " + ahmet.getOgrenciNo());
    }
}

class Kisi {
    protected Kisi(String kimlikKodu) {
        if (kimlikKodu == null || !kimlikKodu.matches("K[0-9]{3}")) {
            throw new IllegalArgumentException("Geçersiz kimlik kodu: " + kimlikKodu);
        }
        System.out.println("Kişi doğrulandı: " + kimlikKodu);
    }
}

final class Ogrenci extends Kisi {
    private static int sayac;
    private final String ogrenciNo;

    Ogrenci(String kimlikKodu, int sinif) {
        super(kimlikKodu);
        if (sinif < 1 || sinif > 4) {
            throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        }
        this.ogrenciNo = Integer.toString(20240000 + ++sayac);
        System.out.println("Öğrenci kaydı tamamlandı: " + ogrenciNo);
    }

    String getOgrenciNo() {
        return ogrenciNo;
    }
}
