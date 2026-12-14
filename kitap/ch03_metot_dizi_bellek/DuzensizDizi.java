import java.util.Arrays;

public class DuzensizDizi {
    public static void main(String[] args) {
        int[] krediler = {4, 6, 3};
        String[] kodlar = new String[3];
        int[][] kayitlar = {{4, 6}, {}, {3}};

        System.out.println("Krediler: " + Arrays.toString(krediler));
        System.out.println("Son geçerli indis: " + (krediler.length - 1));
        System.out.println("Kodların başlangıç değeri: " + Arrays.toString(kodlar));
        System.out.println("Kayıtlar: " + Arrays.deepToString(kayitlar));
        for (int i = 0; i < kayitlar.length; i++) {
            System.out.println("Satır " + i + " uzunluğu: " + kayitlar[i].length);
        }
    }
}
