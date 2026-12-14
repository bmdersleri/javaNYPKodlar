public class SinifDenemeleri {
    public static void main(String[] args) {
        SinifliOgrenci ogrenci = new SinifliOgrenci(4);
        int[] denemeler = {1, 0, 5};
        for (int deger : denemeler) {
            try {
                ogrenci.setSinif(deger);
                System.out.println(deger + " kabul edildi");
            } catch (IllegalArgumentException hata) {
                System.out.println(deger + " reddedildi: " + hata.getMessage());
            }
            System.out.println("Alandaki değer: " + ogrenci.getSinif());
        }

        OnceAtayanOgrenci ikinci = new OnceAtayanOgrenci(2);
        try {
            ikinci.setSinif(9);
        } catch (IllegalArgumentException hata) {
            System.out.println("Önce atayan sürüm: " + hata.getMessage());
        }
        System.out.println("Önce atayan sürümde alan: " + ikinci.getSinif());
    }
}

class SinifliOgrenci {
    private int sinif;

    SinifliOgrenci(int sinif) {
        this.sinif = gecerliSinif(sinif);
    }

    public void setSinif(int sinif) {
        this.sinif = gecerliSinif(sinif);
    }

    public int getSinif() {
        return sinif;
    }

    private static int gecerliSinif(int sinif) {
        if (sinif < 1 || sinif > 4) {
            throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        }
        return sinif;
    }
}

class OnceAtayanOgrenci {
    private int sinif;

    OnceAtayanOgrenci(int sinif) {
        this.sinif = sinif;
    }

    public void setSinif(int sinif) {
        this.sinif = sinif;
        if (sinif < 1 || sinif > 4) {
            throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        }
    }

    public int getSinif() {
        return sinif;
    }
}
