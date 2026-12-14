import java.util.Arrays;

public class EsitlikDeneyi {
    public static void main(String[] args) {
        String katalogKodu = "BLM204";
        String girilenKod = new String("BLM204");
        int[] krediler = {4, 6};
        int[] kopya = Arrays.copyOf(krediler, krediler.length);

        System.out.println(katalogKodu == girilenKod);
        System.out.println(katalogKodu.equals(girilenKod));
        System.out.println(krediler == kopya);
        System.out.println(Arrays.equals(krediler, kopya));
    }
}
