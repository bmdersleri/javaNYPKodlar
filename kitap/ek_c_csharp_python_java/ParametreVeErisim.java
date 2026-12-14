public class ParametreVeErisim {
    // ref/out yoktur; birden çok değer bir record ile döndürülür
    record KrediOzeti(int toplam, int dersSayisi) {}

    static class Ogrenci {
        private final String ogrenciNo; // C#: { get; } biçimindeki salt okunur property
        private int sinif;              // C#: doğrulamalı { get; set; }

        Ogrenci(String ogrenciNo, int sinif) {
            this.ogrenciNo = ogrenciNo;
            setSinif(sinif);
        }

        public String getOgrenciNo() { return ogrenciNo; }

        public int getSinif() { return sinif; }

        public void setSinif(int sinif) {
            if (sinif < 1 || sinif > 4) {
                throw new IllegalArgumentException("Geçersiz sınıf: " + sinif);
            }
            this.sinif = sinif;
        }
    }

    static void degistir(int[] dizi) {
        dizi[0] = 0;          // ortak dizinin hücresi değişir
        dizi = new int[] {9}; // yalnızca yerel kopya yeni diziye bağlanır
    }

    static KrediOzeti ozetle(int... krediler) { // C#: params int[], Python: *krediler
        int toplam = 0;
        for (int kredi : krediler) {
            toplam += kredi;
        }
        return new KrediOzeti(toplam, krediler.length);
    }

    public static void main(String[] args) {
        int[] krediler = {4, 3};
        degistir(krediler);
        System.out.println("krediler[0] = " + krediler[0] + ", length = " + krediler.length);

        KrediOzeti ozet = ozetle(4, 3, 5);
        System.out.println(ozet + " -> toplam() = " + ozet.toplam());

        Ogrenci ogrenci = new Ogrenci("2027001", 2);
        ogrenci.setSinif(3); // C#: ogrenci.Sinif = 3;
        System.out.println(ogrenci.getOgrenciNo() + " sınıf " + ogrenci.getSinif());
        try {
            ogrenci.setSinif(7);
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getMessage());
        }
    }
}
