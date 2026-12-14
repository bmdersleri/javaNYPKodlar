public class ReferansVeTakmaAd {
    public static void main(String[] args) {
        // var ile tip çıkarımı: ogrenciA yine de Ogrenci türünde bir referanstır
        var ogrenciA = new Ogrenci("Hatice Kırbaş", 2);
        // Yeni nesne oluşmaz, aynı nesneye ikinci bir referans atanır
        Ogrenci ogrenciB = ogrenciA;
        ogrenciB.sinif = 3;
        System.out.println("ogrenciA.sinif: " + ogrenciA.sinif);
        Ogrenci ogrenciC = new Ogrenci("Hatice Kırbaş", 3);
        System.out.println("A == B: " + (ogrenciA == ogrenciB));
        System.out.println("A == C: " + (ogrenciA == ogrenciC));
        // null: referans var ama gösterdiği nesne yok
        Ogrenci ogrenciD = null;
        try {
            System.out.println(ogrenciD.ad);
        } catch (NullPointerException hata) {
            System.out.println("ogrenciD.ad: " + hata.getClass().getSimpleName());
        }
    }
}

class Ogrenci {
    String ad;
    int sinif;

    Ogrenci(String ad, int sinif) {
        this.ad = ad;
        this.sinif = sinif;
    }
}
