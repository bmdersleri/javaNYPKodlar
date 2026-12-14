import java.util.Arrays;

public class DegerAktarimi {
    static void dene(int tekKredi, int[] krediler) {
        tekKredi += 1;
        krediler[0] = tekKredi;
        krediler = new int[] {9};
        System.out.println("Metot içinde: " + Arrays.toString(krediler));
    }

    public static void main(String[] args) {
        int tekKredi = 4;
        int[] krediler = {4, 6, 3};
        dene(tekKredi, krediler);
        System.out.println("İlkel değer: " + tekKredi);
        System.out.println("Çağıranın dizisi: " + Arrays.toString(krediler));
    }
}
