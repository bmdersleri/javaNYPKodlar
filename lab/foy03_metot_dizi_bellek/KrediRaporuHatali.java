public class KrediRaporuHatali {
    static int toplamKredi(int[][] kayitlar) {
        int toplam = 0;
        for (int satir = 0; satir < kayitlar.length; satir++) {
            for (int sutun = 0; sutun < kayitlar[0].length; sutun++) {
                toplam += kayitlar[satir][sutun];
            }
        }
        return toplam;
    }

    public static void main(String[] args) {
        int[][] kisaIlkSatir = {{3}, {4, 6}, {5, 3, 4}};
        int[][] uzunIlkSatir = {{4, 6}, {3}, {5, 3, 4}};
        System.out.println("Birinci test, beklenen 25: " + toplamKredi(kisaIlkSatir));
        try {
            System.out.println("İkinci test, beklenen 25: " + toplamKredi(uzunIlkSatir));
        } catch (ArrayIndexOutOfBoundsException hata) {
            System.out.println("İkinci test durdu: " + hata.getClass().getSimpleName());
        }
    }
}
