import java.util.Arrays;

public class KayitMasasi {
    static void kayitDene(Ogrenci ogrenci, Ders ders) {
        String durum = ogrenci.dersEkle(ders) ? "Kabul" : "Ret";
        System.out.println(durum + ": " + ogrenci.getAd() + " — " + ders.getKod());
    }
    public static void main(String[] args) {
        OgretimUyesi hoca = new OgretimUyesi("Elif Cömert", "Doç. Dr.");
        Ders nesneyeYonelik = new Ders("BLM204", "Nesneye Yönelik Programlama", 4, hoca);
        Ders veriYapilari = new Ders("BLM202", "Veri Yapıları", 5, hoca);
        Ders ayrikMatematik = new Ders("MAT201", "Ayrık Matematik", 3, null);
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", 2), ahmet = new Ogrenci("Ahmet Çifci", 1);
        System.out.println("Numaralar: " + hatice.getOgrenciNo() + ", " + ahmet.getOgrenciNo());
        System.out.println(nesneyeYonelik.ozetMetni());
        System.out.println(ayrikMatematik.ozetMetni());
        kayitDene(hatice, nesneyeYonelik);
        kayitDene(hatice, veriYapilari);
        kayitDene(hatice, ayrikMatematik);
        kayitDene(hatice, nesneyeYonelik);
        kayitDene(ahmet, ayrikMatematik);
        try {
            hatice.setSinif(99);
        } catch (IllegalArgumentException hata) {
            System.out.println("Sınıf düzeltmesi: " + hata.getMessage());
        }
        Ders[] rapor = hatice.getKayitliDersler();
        rapor[0] = ayrikMatematik;
        System.out.println("Rapor kopyasının ilk dersi: " + rapor[0].getKod());
        System.out.println("Gerçek kaydın ilk dersi: " + hatice.getKayitliDersler()[0].getKod());
        System.out.println(hatice.getAd() + " — sınıf: " + hatice.getSinif()
                + ", kredi: " + hatice.toplamKredi() + "/" + Ogrenci.AZAMI_KREDI);
        System.out.println(ahmet.getAd() + " — kredi: " + ahmet.toplamKredi());
    }
}

final class OgretimUyesi {
    private final String ad, unvan;
    OgretimUyesi(String ad, String unvan) {
        if (ad == null || ad.isBlank() || unvan == null || unvan.isBlank())
            throw new IllegalArgumentException("Öğretim üyesinin adı ve unvanı gerekli");
        this.ad = ad; this.unvan = unvan;
    }
    public String tamAd() { return unvan + " " + ad; }
}

final class Ders {
    private final String kod, ad;
    private final int kredi;
    private final OgretimUyesi dersiVeren;
    Ders(String kod, String ad, int kredi, OgretimUyesi dersiVeren) {
        if (kod == null || kod.isBlank() || ad == null || ad.isBlank() || kredi < 1 || kredi > 10)
            throw new IllegalArgumentException("Geçersiz ders bilgisi");
        this.kod = kod; this.ad = ad;
        this.kredi = kredi; this.dersiVeren = dersiVeren;
    }
    public String getKod() { return kod; }
    public int getKredi() { return kredi; }
    public String ozetMetni() {
        String hoca = dersiVeren == null ? "atanmamış" : dersiVeren.tamAd();
        return kod + " — " + ad + " (" + kredi + " kredi), öğretim üyesi: " + hoca;
    }
}

final class Ogrenci {
    public static final int AZAMI_KREDI = 10;
    private static int sayac;
    private final String ad, ogrenciNo;
    private int sinif;
    private final Ders[] kayitliDersler = new Ders[4];
    private int dersSayisi;
    Ogrenci(String ad, int sinif) {
        if (ad == null || ad.isBlank()) throw new IllegalArgumentException("Öğrenci adı boş olamaz");
        this.ad = ad;
        this.sinif = gecerliSinif(sinif);
        this.ogrenciNo = Integer.toString(20240000 + ++sayac);
    }
    public String getAd() { return ad; }
    public String getOgrenciNo() { return ogrenciNo; }
    public int getSinif() { return sinif; }
    public void setSinif(int sinif) { this.sinif = gecerliSinif(sinif); }
    public Ders[] getKayitliDersler() { return Arrays.copyOf(kayitliDersler, dersSayisi); }
    public boolean dersEkle(Ders ders) {
        if (ders == null) throw new IllegalArgumentException("Eklenecek ders gerekli");
        if (dersSayisi == kayitliDersler.length || toplamKredi() + ders.getKredi() > AZAMI_KREDI) return false;
        for (int i = 0; i < dersSayisi; i++)
            if (kayitliDersler[i].getKod().equals(ders.getKod())) return false;
        kayitliDersler[dersSayisi++] = ders;
        return true;
    }
    public int toplamKredi() {
        int toplam = 0;
        for (int i = 0; i < dersSayisi; i++) toplam += kayitliDersler[i].getKredi();
        return toplam;
    }
    private static int gecerliSinif(int sinif) {
        if (sinif < 1 || sinif > 4) throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        return sinif;
    }
}
