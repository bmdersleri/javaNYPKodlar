public class LabThisZinciri {
    public static void main(String[] args) {
        GeciciKart kart = new GeciciKart("Hatice", "20240001");
        System.out.println("Kartın süresi: " + kart.getGun() + " gün");
    }
}

class KartKaydi {
    KartKaydi(String ad) {
        System.out.println("1. Kart sahibinin adı: " + ad);
    }
}

class OgrenciKarti extends KartKaydi {
    OgrenciKarti(String ad, String ogrenciNo) {
        super(ad);
        System.out.println("2. Öğrenci numarası: " + ogrenciNo);
    }
}

final class GeciciKart extends OgrenciKarti {
    private final int gun;

    GeciciKart(String ad, String ogrenciNo) {
        this(ad, ogrenciNo, 7);
        System.out.println("4. Varsayılan süre kullanıldı.");
    }

    GeciciKart(String ad, String ogrenciNo, int gun) {
        super(ad, ogrenciNo);
        this.gun = gun;
        System.out.println("3. Geçici kart süresi: " + this.gun);
    }

    int getGun() {
        return gun;
    }
}
