import java.util.Locale;

public class MetinTahmini {
    public static void main(String[] args) {
        String ad = "ali";
        ad.toUpperCase();
        System.out.println(ad);

        String kod = "BM201";
        String girilen = new String("BM201");
        System.out.println((kod == girilen) + " " + kod.equals(girilen) + " " + "bm201".equalsIgnoreCase(kod));
        System.out.println("Elif".compareTo("Rıfat") + " " + "BM".compareTo("BM201"));
        System.out.println("Programlama".substring(3, 7) + " " + "a,b,,c".split(",").length);

        StringBuilder ters = new StringBuilder("BM204").reverse();
        System.out.println(ters + " " + ters.length());

        // Büyük harfe çevirme dil ayarına bağlıdır
        System.out.println("title".toUpperCase(Locale.ROOT) + " " + "title".toUpperCase(Locale.forLanguageTag("tr")));
    }
}
