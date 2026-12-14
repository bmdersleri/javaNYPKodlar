public class KalitimliKayitMasasi {
    public static void main(String[] args) {
        OgretimUyesi elif = new OgretimUyesi("Elif Cömert", "elif@uni.example", "K201", "Doç. Dr.");
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", "hatice@uni.example", "K101", 2);
        try { new Ogrenci("İdil Ak", "idil@dis.example", "K103", 2); }
        catch (IllegalArgumentException hata) { System.out.println("Kayıt reddedildi: " + hata.getMessage()); }
        Ogrenci ahmet = new Ogrenci("Ahmet Çifci", "ahmet@uni.example", "K102", 1);
        Ders nyp = new Ders("BLM204", "Nesneye Yönelik Programlama", 4, elif);
        Ders veri = new Ders("BLM202", "Veri Yapıları", 5, elif);
        Ders matematik = new Ders("MAT201", "Ayrık Matematik", 3, null);
        System.out.println(matematik.ozetMetni());
        System.out.println("Öğretim üyesi ataması: " + elif.atamayiKaydet(nyp));
        System.out.println("Atanmamış dersin eklenmesi: " + elif.atamayiKaydet(matematik));
        System.out.println("Hatice, BLM204: " + hatice.dersEkle(nyp));
        System.out.println("Hatice, BLM202: " + hatice.dersEkle(veri));
        System.out.println("Hatice, MAT201: " + hatice.dersEkle(matematik));
        System.out.println("Ahmet, MAT201: " + ahmet.dersEkle(matematik));
        System.out.println(hatice.tanitim());
        System.out.println(ahmet.tanitim());
        System.out.println(elif.tanitim());
    }
}

class Kisi {
    private final String ad, eposta, kimlikKodu;
    protected Kisi(String ad, String eposta, String kimlikKodu) {
        if (ad == null || ad.isBlank()) throw new IllegalArgumentException("Kişi adı gerekli");
        if (eposta == null || !eposta.matches("[^@\\s]+@uni\\.example"))
            throw new IllegalArgumentException("Geçersiz e-posta: " + eposta);
        if (kimlikKodu == null || !kimlikKodu.matches("K[0-9]{3}"))
            throw new IllegalArgumentException("Geçersiz kimlik kodu: " + kimlikKodu);
        this.ad = ad; this.eposta = eposta; this.kimlikKodu = kimlikKodu;
        System.out.println("Kişi doğrulandı: " + this.kimlikKodu);
    }
    public final String getAd() { return ad; }
    public final String getEposta() { return eposta; }
    protected final String kimlikEtiketi() { return kimlikKodu + " — " + ad; }
    public String tanitim() { return kimlikEtiketi() + " — " + getEposta(); }
}

final class Ogrenci extends Kisi {
    public static final int AZAMI_KREDI = 10;
    private static int sayac;
    private final String ogrenciNo;
    private final int sinif;
    private final Ders[] kayitliDersler = new Ders[4];
    private int dersSayisi;
    Ogrenci(String ad, String eposta, String kimlikKodu, int sinif) {
        super(ad, eposta, kimlikKodu);
        if (sinif < 1 || sinif > 4) throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        this.sinif = sinif;
        this.ogrenciNo = Integer.toString(20240000 + ++sayac);
        System.out.println("Öğrenci kaydı tamamlandı: " + ogrenciNo);
    }
    public String getOgrenciNo() { return ogrenciNo; }
    public boolean dersEkle(Ders ders) {
        if (dersSayisi == kayitliDersler.length || toplamKredi() + ders.getKredi() > AZAMI_KREDI) return false;
        kayitliDersler[dersSayisi++] = ders; return true;
    }
    public int toplamKredi() {
        int toplam = 0;
        for (int i = 0; i < dersSayisi; i++) toplam += kayitliDersler[i].getKredi();
        return toplam;
    }
    @Override
    public String tanitim() { return super.tanitim() + " — öğrenci no: " + ogrenciNo + ", sınıf: " + sinif + ", kredi: " + toplamKredi(); }
}

final class OgretimUyesi extends Kisi {
    private final String unvan;
    private final Ders[] verdigiDersler = new Ders[4];
    private int dersSayisi;
    OgretimUyesi(String ad, String eposta, String kimlikKodu, String unvan) {
        super(ad, eposta, kimlikKodu);
        if (unvan == null || unvan.isBlank()) throw new IllegalArgumentException("Öğretim üyesinin unvanı gerekli");
        this.unvan = unvan;
        System.out.println("Öğretim üyesi kaydı tamamlandı: " + tamAd());
    }
    public String tamAd() { return unvan + " " + getAd(); }
    public boolean atamayiKaydet(Ders ders) {
        if (ders.getDersiVeren() != this || dersSayisi == verdigiDersler.length) return false;
        verdigiDersler[dersSayisi++] = ders; return true;
    }
    @Override
    public String tanitim() { return super.tanitim() + " — unvan: " + unvan + ", verilen ders: " + dersSayisi; }
}

final class Ders {
    private final String kod, ad;
    private final int kredi;
    private final OgretimUyesi dersiVeren;
    Ders(String kod, String ad, int kredi, OgretimUyesi dersiVeren) { this.kod = kod; this.ad = ad; this.kredi = kredi; this.dersiVeren = dersiVeren; }
    public int getKredi() { return kredi; }
    public OgretimUyesi getDersiVeren() { return dersiVeren; }
    public String ozetMetni() {
        String hoca = dersiVeren == null ? "atanmamış" : dersiVeren.tamAd();
        return kod + " — " + ad + " (" + kredi + " kredi), öğretim üyesi: " + hoca;
    }
}
