import java.util.Locale;

public class StringNotlar {
    static double katsayi(String harf) {
        return switch (harf) {
            case "AA" -> 4.0;
            case "BA" -> 3.5;
            case "BB" -> 3.0;
            case "CB" -> 2.5;
            default -> 0.0;
        };
    }

    public static void main(String[] args) {
        for (String harf : new String[] {"AA", "aa", "A A", "FF"}) {
            System.out.println(harf + " -> " + String.format(Locale.ROOT, "%.2f", katsayi(harf)));
        }
    }
}
