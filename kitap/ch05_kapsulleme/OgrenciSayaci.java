public class OgrenciSayaci {
    public static void main(String[] args) {
        NumaraliOgrenci hatice = new NumaraliOgrenci("Hatice");
        NumaraliOgrenci ahmet = new NumaraliOgrenci("Ahmet");
        System.out.println(hatice.getAd() + " — " + hatice.getNumara());
        System.out.println(ahmet.getAd() + " — " + ahmet.getNumara());
        System.out.println("Üretilen numara sayısı: " + NumaraliOgrenci.uretilenNumaraSayisi());
        System.out.println("Azami kredi: " + NumaraliOgrenci.AZAMI_KREDI);
    }
}

class NumaraliOgrenci {
    public static final int AZAMI_KREDI = 10;
    private static int sayac;
    private final String ad;
    private final int numara;

    NumaraliOgrenci(String ad) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Öğrenci adı boş olamaz");
        }
        this.ad = ad;
        this.numara = 20240000 + ++sayac;
    }

    String getAd() { return ad; }
    int getNumara() { return numara; }
    static int uretilenNumaraSayisi() { return sayac; }
}
