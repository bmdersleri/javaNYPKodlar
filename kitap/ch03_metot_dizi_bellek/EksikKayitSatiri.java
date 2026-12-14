public class EksikKayitSatiri {
    public static void main(String[] args) {
        int[][] kayitlar = new int[3][];
        kayitlar[0] = new int[] {4, 6};
        kayitlar[2] = new int[0];

        System.out.println("Dış dizinin uzunluğu: " + kayitlar.length);
        System.out.println("İlk satırın uzunluğu: " + kayitlar[0].length);
        System.out.println("İkinci satır null mı: " + (kayitlar[1] == null));
        try {
            System.out.println(kayitlar[1].length);
        } catch (NullPointerException hata) {
            System.out.println("Yakalanan istisna: " + hata.getClass().getSimpleName());
        }
        System.out.println("Son satırın uzunluğu: " + kayitlar[2].length);
    }
}
