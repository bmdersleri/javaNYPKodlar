public class SinifDuzeltme {
    public static void main(String[] args) {
        SinifliOgrenci ogrenci = new SinifliOgrenci(1);
        ogrenci.setSinif(4);
        System.out.println("Kabul edilen sınıf: " + ogrenci.getSinif());
        try {
            ogrenci.setSinif(99);
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getMessage());
        }
        System.out.println("Reddedilen atamadan sonra: " + ogrenci.getSinif());
        try {
            new SinifliOgrenci(0);
        } catch (IllegalArgumentException hata) {
            System.out.println("Kurucu reddetti: " + hata.getMessage());
        }
    }
}

class SinifliOgrenci {
    private int sinif;
    SinifliOgrenci(int sinif) { this.sinif = gecerliSinif(sinif); }
    public void setSinif(int sinif) { this.sinif = gecerliSinif(sinif); }
    public int getSinif() { return sinif; }
    private static int gecerliSinif(int sinif) {
        if (sinif < 1 || sinif > 4) throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        return sinif;
    }
}
