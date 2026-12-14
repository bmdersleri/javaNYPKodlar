public class KurucuSirasi {
    public static void main(String[] args) {
        System.out.println("Geçici kart isteniyor.");
        GeciciKart kart = new GeciciKart("Hatice", "20240001", 7);
        System.out.println("Kartın süresi: " + kart.getGun() + " gün");
    }
}

class KartKaydi {
    private final String ad;

    KartKaydi(String ad) {
        this.ad = ad;
        System.out.println("1. Kart sahibinin adı: " + this.ad);
    }
}

class OgrenciKarti extends KartKaydi {
    private final String ogrenciNo;

    OgrenciKarti(String ad, String ogrenciNo) {
        super(ad);
        this.ogrenciNo = ogrenciNo;
        System.out.println("2. Öğrenci numarası: " + this.ogrenciNo);
    }
}

final class GeciciKart extends OgrenciKarti {
    private final int gun;

    GeciciKart(String ad, String ogrenciNo, int gun) {
        super(ad, ogrenciNo);
        this.gun = gun;
        System.out.println("3. Geçici kart süresi: " + this.gun);
    }

    int getGun() {
        return gun;
    }
}
