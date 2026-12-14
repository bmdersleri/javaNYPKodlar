public class NesneYasamDongusu {
    public static void main(String[] args) {
        // 1) Oluşturma: new ile öbekte nesne yaratılır, kurucu çalışır
        var gecici = new Ogrenci("Yasemin Cömert");
        Ogrenci yedekReferans = gecici;
        // 2) Kullanma: iki referans da aynı nesneyi etkiler
        gecici.ziyaretSayisiniArtir();
        yedekReferans.ziyaretSayisiniArtir();
        System.out.println("Ziyaret sayısı: " + gecici.ziyaretSayisi);
        // 3) Bir referansı bırakmak nesneyi erişilemez yapmaz
        gecici = null;
        System.out.println("Yedek hâlâ erişiyor: " + yedekReferans.ad);
        // 4) Son referans da bırakılınca nesneye ulaşan yol kalmaz
        yedekReferans = null;
        System.out.println("İki referans da boş: " + (gecici == null && yedekReferans == null));
    }
}

class Ogrenci {
    String ad;
    int ziyaretSayisi;

    Ogrenci(String ad) {
        this.ad = ad;
    }

    void ziyaretSayisiniArtir() {
        ziyaretSayisi++;
    }
}
