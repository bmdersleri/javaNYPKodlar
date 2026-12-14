// File: NotOrtalamasi.java
// JShell oturumundaki ifadelerin kalıcı bir dosyaya taşınmış hâli
import java.util.Locale;

public class NotOrtalamasi {
    public static void main(String[] args) {
        // Oturumdaki değişkenler burada main metodunun içinde yaşar
        int vizeNotu = 70;
        int finalNotu = 85;
        double ortalama = (vizeNotu + finalNotu) / 2.0;
        String dersAdi = "java programlama";

        // Dosyada her deyim noktalı virgülle biter
        System.out.println("Ortalama: " + ortalama);
        System.out.println(dersAdi.toUpperCase(Locale.ROOT));
        System.out.println("Uzunluk: " + dersAdi.length());
    }
}
