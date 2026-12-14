import java.util.Arrays;

public class CerceveCiz {
    static void degistir(int sayi, int[] dizi) {
        sayi = 9;
        dizi[0] = 9;
        dizi = new int[] {1};
        System.out.println("Metot sonunda: " + sayi + " " + Arrays.toString(dizi));
    }

    public static void main(String[] args) {
        int kredi = 4;
        int[] krediler = {4, 6};
        int[] rapor = krediler;
        degistir(kredi, krediler);
        System.out.println("kredi: " + kredi);
        System.out.println("krediler: " + Arrays.toString(krediler));
        System.out.println("rapor: " + Arrays.toString(rapor));
        System.out.println("Aynı dizi: " + (rapor == krediler));
    }
}
