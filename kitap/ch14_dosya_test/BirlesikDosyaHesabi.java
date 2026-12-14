import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;

public class BirlesikDosyaHesabi {
    public static void main(String[] args) {
        try {
            Path dizin = Files.createTempDirectory("jnyp-");
            Path dosya = dizin.resolve("transkript.csv");
            try {
                Files.writeString(dosya, "NYP101;80\nNYP103;85\n", StandardCharsets.UTF_8);
                List<String> satirlar = Files.readAllLines(dosya, StandardCharsets.UTF_8);
                int toplam = 0;
                for (String satir : satirlar) { toplam += Integer.parseInt(satir.split(";", -1)[1]); }
                double ortalama = (double) toplam / satirlar.size();
                System.out.printf(Locale.forLanguageTag("tr-TR"), "%.2f%n", ortalama);
            } finally {
                try { Files.deleteIfExists(dosya); }
                finally { Files.deleteIfExists(dizin); }
            }
        } catch (IOException hata) {
            System.out.println("Dosya işlemi: " + hata.getClass().getSimpleName());
        }
    }
}
