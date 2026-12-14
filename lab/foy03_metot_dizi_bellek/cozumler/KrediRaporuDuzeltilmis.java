public class KrediRaporuDuzeltilmis {
    static int toplamKredi(int[][] kayitlar) {
        int toplam = 0;
        for (int satir = 0; satir < kayitlar.length; satir++) {
            int[] krediler = kayitlar[satir];
            for (int sutun = 0; sutun < krediler.length; sutun++) {
                toplam += krediler[sutun];
            }
        }
        return toplam;
    }

    public static void main(String[] args) {
        int[][] kisaIlkSatir = {{3}, {4, 6}, {5, 3, 4}};
        int[][] uzunIlkSatir = {{4, 6}, {3}, {5, 3, 4}};
        int[][] bosSatirliKayitlar = {{4, 6}, {}, {5, 3, 4}};
        System.out.println("Birinci test, beklenen 25: " + toplamKredi(kisaIlkSatir));
        System.out.println("İkinci test, beklenen 25: " + toplamKredi(uzunIlkSatir));
        System.out.println("Boş satırla toplam: " + toplamKredi(bosSatirliKayitlar));
        System.out.println("Boş dış dizide toplam: " + toplamKredi(new int[0][]));
    }
}
