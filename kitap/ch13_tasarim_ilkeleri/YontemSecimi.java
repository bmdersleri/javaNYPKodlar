import java.util.Locale;

public class YontemSecimi {
    static double puan(String yontem, int vize, int finalPuani) {
        if ("ağırlıklı".equals(yontem)) {
            return vize * 0.4 + finalPuani * 0.6;
        } else if ("final".equals(yontem)) {
            return finalPuani;
        }
        throw new IllegalArgumentException("Bilinmeyen yöntem: " + yontem);
    }

    public static void main(String[] args) {
        System.out.printf(Locale.ROOT, "%.2f%n", puan("ağırlıklı", 70, 90));
        System.out.printf(Locale.ROOT, "%.2f%n", puan("final", 70, 90));
    }
}
