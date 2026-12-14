public class BaglamaDeneyi {
    static String raporSinifi(Kisi kisi) {
        return "Genel kişi raporu";
    }

    static String raporSinifi(Ogrenci ogrenci) {
        return "Öğrenci raporu";
    }

    public static void main(String[] args) {
        Ogrenci hatice = new Ogrenci("Hatice");
        Kisi kisi = hatice;
        System.out.println("Örnek metodu: " + kisi.tanitim());
        System.out.println("Alan, kişi türü: " + kisi.rol);
        System.out.println("Alan, öğrenci türü: " + hatice.rol);
        System.out.println("Sınıf metodu, kişi: " + Kisi.raporBasligi());
        System.out.println("Sınıf metodu, öğrenci: " + Ogrenci.raporBasligi());
        System.out.println("Aşırı yükleme, kişi: " + raporSinifi(kisi));
        System.out.println("Aşırı yükleme, öğrenci: " + raporSinifi(hatice));

        kisi = new OgretimUyesi("Elif");
        System.out.println("Yeni alıcı: " + kisi.tanitim());
    }
}

class Kisi {
    private final String ad;
    final String rol = "Kişi";

    Kisi(String ad) {
        this.ad = ad;
    }

    public String tanitim() {
        return ad;
    }

    static String raporBasligi() {
        return "Kişi bilgisi";
    }
}

final class Ogrenci extends Kisi {
    final String rol = "Öğrenci";

    Ogrenci(String ad) {
        super(ad);
    }

    @Override
    public String tanitim() {
        return super.tanitim() + " | öğrenci";
    }

    static String raporBasligi() {
        return "Öğrenci bilgisi";
    }
}

final class OgretimUyesi extends Kisi {
    OgretimUyesi(String ad) {
        super(ad);
    }

    @Override
    public String tanitim() {
        return super.tanitim() + " | öğretim üyesi";
    }
}
