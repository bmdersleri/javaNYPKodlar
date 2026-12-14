public class KampusTahsilati {
    static void tahsilatYaz(String baslik, Ucretlendirilebilir[] kalemler) {
        System.out.println(baslik);
        int toplam = 0;
        for (Ucretlendirilebilir kalem : kalemler) {
            System.out.println(kalem.tahsilatSatiri());
            toplam += kalem.tutarHesapla();
        }
        System.out.println("Tahsilat toplamı: " + toplam + " TL");
    }

    public static void main(String[] args) {
        Ucretlendirilebilir ders = new DersKayitBedeli("BLM205", 3, 100);
        Ucretlendirilebilir yurt = new YurtKaydi(5);
        Ucretlendirilebilir kutuphane = new GecikmeCezasi(12);
        Ucretlendirilebilir[] ilk = {ders, yurt, kutuphane};
        Ucretlendirilebilir[] kartli = {ders, yurt, kutuphane, new LaboratuvarKarti(80)};

        tahsilatYaz("İlk döküm", ilk);
        tahsilatYaz("Kartlı döküm", kartli);
    }
}

interface Ucretlendirilebilir {
    String aciklama();

    int tutarHesapla();

    default String tahsilatSatiri() {
        return aciklama() + " | " + tutarHesapla() + " TL";
    }
}

final class DersKayitBedeli implements Ucretlendirilebilir {
    private final String kod;
    private final int kredi;
    private final int birimBedel;

    DersKayitBedeli(String kod, int kredi, int birimBedel) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}")
                || kredi < 1 || kredi > 13 || birimBedel < 0 || birimBedel > 1000) {
            throw new IllegalArgumentException("Geçersiz ders bedeli");
        }
        this.kod = kod;
        this.kredi = kredi;
        this.birimBedel = birimBedel;
    }

    @Override
    public String aciklama() {
        return "Ders kaydı: " + kod;
    }

    @Override
    public int tutarHesapla() {
        return kredi * birimBedel;
    }
}

final class YurtKaydi implements Ucretlendirilebilir {
    private static final int GECELIK = 120;
    private final int gece;

    YurtKaydi(int gece) {
        if (gece < 1 || gece > 365) {
            throw new IllegalArgumentException("Gece sayısı aralık dışında");
        }
        this.gece = gece;
    }

    @Override
    public String aciklama() {
        return "Yurt kaydı";
    }

    @Override
    public int tutarHesapla() {
        return gece * GECELIK;
    }

    @Override
    public String tahsilatSatiri() {
        return Ucretlendirilebilir.super.tahsilatSatiri() + " (" + gece + " gece)";
    }
}

final class GecikmeCezasi implements Ucretlendirilebilir {
    private final int gun;

    GecikmeCezasi(int gun) {
        if (gun < 0 || gun > 365) {
            throw new IllegalArgumentException("Gecikme günü aralık dışında");
        }
        this.gun = gun;
    }

    @Override
    public String aciklama() {
        return "Kütüphane gecikmesi";
    }

    @Override
    public int tutarHesapla() {
        return Math.min(gun * 10, 100);
    }
}

final class LaboratuvarKarti implements Ucretlendirilebilir {
    private final int bedel;

    LaboratuvarKarti(int bedel) {
        if (bedel < 0 || bedel > 1000) {
            throw new IllegalArgumentException("Kart bedeli aralık dışında");
        }
        this.bedel = bedel;
    }

    @Override
    public String aciklama() {
        return "Laboratuvar kartı";
    }

    @Override
    public int tutarHesapla() {
        return bedel;
    }
}
