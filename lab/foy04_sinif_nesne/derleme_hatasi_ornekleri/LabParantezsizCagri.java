public class LabParantezsizCagri {
    public static void main(String[] args) {
        Ogrenci hatice = new Ogrenci("Hatice Kırbaş", 2);
        int sonraki = hatice.sonrakiSinif;
        System.out.println("Sonraki sınıf: " + sonraki);
    }
}

class Ogrenci {
    String ad;
    int sinif;

    Ogrenci(String ad, int sinif) {
        this.ad = ad;
        this.sinif = sinif;
    }

    int sonrakiSinif() {
        return sinif + 1;
    }
}
