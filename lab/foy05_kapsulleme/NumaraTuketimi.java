public class NumaraTuketimi {
    public static void main(String[] args) {
        DenetleyenKayit ilk = new DenetleyenKayit(2);
        try {
            new DenetleyenKayit(7);
        } catch (IllegalArgumentException hata) {
            System.out.println("Denetleyen sürüm reddetti: " + hata.getMessage());
        }
        DenetleyenKayit ikinci = new DenetleyenKayit(3);
        System.out.println("Önce denetleyen: " + ilk.getNumara() + ", " + ikinci.getNumara());

        SayanKayit ucuncu = new SayanKayit(2);
        try {
            new SayanKayit(7);
        } catch (IllegalArgumentException hata) {
            System.out.println("Sayan sürüm reddetti: " + hata.getMessage());
        }
        SayanKayit dorduncu = new SayanKayit(3);
        System.out.println("Önce sayan: " + ucuncu.getNumara() + ", " + dorduncu.getNumara());
    }
}

class DenetleyenKayit {
    private static int sayac;
    private final int sinif;
    private final int numara;

    DenetleyenKayit(int sinif) {
        if (sinif < 1 || sinif > 4) {
            throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        }
        this.sinif = sinif;
        this.numara = 20240000 + ++sayac;
    }

    int getNumara() {
        return numara;
    }
}

class SayanKayit {
    private static int sayac;
    private final int sinif;
    private final int numara;

    SayanKayit(int sinif) {
        this.numara = 20240000 + ++sayac;
        if (sinif < 1 || sinif > 4) {
            throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        }
        this.sinif = sinif;
    }

    int getNumara() {
        return numara;
    }
}
