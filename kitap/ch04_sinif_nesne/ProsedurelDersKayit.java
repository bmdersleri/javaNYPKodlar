public class ProsedurelDersKayit {

    // Üç dizi aynı indeksle aynı öğrenciyi temsil etmek zorundadır
    static void listele(String[] ogrenciAdlari, int[] alinanKrediler, double[] notOrtalamalari) {
        for (int sira = 0; sira < ogrenciAdlari.length; sira++) {
            System.out.println(ogrenciAdlari[sira] + " | kredi: " + alinanKrediler[sira]
                    + " | ortalama: " + notOrtalamalari[sira]);
        }
    }

    // Yer değiştirme: iki öğrencinin bilgisi dizilerde karşılıklı taşınır
    static void yerDegistir(String[] ogrenciAdlari, int[] alinanKrediler,
                            double[] notOrtalamalari, int birinci, int ikinci) {
        String geciciAd = ogrenciAdlari[birinci];
        ogrenciAdlari[birinci] = ogrenciAdlari[ikinci];
        ogrenciAdlari[ikinci] = geciciAd;

        double geciciOrtalama = notOrtalamalari[birinci];
        notOrtalamalari[birinci] = notOrtalamalari[ikinci];
        notOrtalamalari[ikinci] = geciciOrtalama;
    }

    public static void main(String[] args) {
        // Her öğrencinin verisi üç ayrı dizide parçalanmış durumda
        String[] ogrenciAdlari = {"Hatice", "Ahmet", "Yasemin"};
        int[] alinanKrediler = {18, 24, 30};
        double[] notOrtalamalari = {2.5, 3.1, 3.8};

        listele(ogrenciAdlari, alinanKrediler, notOrtalamalari);

        // Ortalaması en yüksek öğrenci listenin başına alınıyor
        yerDegistir(ogrenciAdlari, alinanKrediler, notOrtalamalari, 0, 2);
        System.out.println("--- yer değiştirmeden sonra ---");
        listele(ogrenciAdlari, alinanKrediler, notOrtalamalari);
    }
}
