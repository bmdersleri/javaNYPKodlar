import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

enum Donem { GUZ, BAHAR }
enum HarfNotu { AA, BB }
record Ders(String kod, String ad, int kredi) {}
record TranskriptSatiri(Donem donem, Ders ders, HarfNotu harf) {}

public class MetinDosyasi {
    public static void main(String[] args) {
        try {
            Path dizin = Files.createTempDirectory("jnyp-");
            Path dosya = dizin.resolve("transkript.csv");
            try {
                List<String> satirlar = List.of("donem;kod;ad;kredi;harf",
                        "GUZ;NYP101;Yazılım;4;AA", "BAHAR;OR101;Çağdaş Ağ Çalışmaları;3;BB");
                Files.writeString(dosya, String.join("\n", satirlar) + "\n", StandardCharsets.UTF_8);
                System.out.println(Files.exists(dosya));
                System.out.print(Files.readString(dosya, StandardCharsets.UTF_8));
                System.out.println("Satır sayısı: " + Files.readAllLines(dosya, StandardCharsets.UTF_8).size());
            } finally {
                try { Files.deleteIfExists(dosya); }
                finally { Files.deleteIfExists(dizin); }
            }
        } catch (IOException hata) {
            System.out.println("Dosya işlemi: " + hata.getClass().getSimpleName());
        }
    }
}
