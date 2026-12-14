import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.BufferedReader;

public class TamponluOkuma {
    public static void main(String[] args) {
        try {
            Path dizin = Files.createTempDirectory("jnyp-");
            Path dosya = dizin.resolve("transkript.csv");
            try {
                Files.writeString(dosya, "NYP101;Yazılım\nNYP105;Ağlar\n", StandardCharsets.UTF_8);
                try (BufferedReader okuyucu = Files.newBufferedReader(dosya, StandardCharsets.UTF_8)) {
                    String satir;
                    while ((satir = okuyucu.readLine()) != null) {
                        if (!satir.contains(";")) { throw new IOException("Ayırıcı yok."); }
                        System.out.println(satir);
                    }
                }
            } finally {
                try { Files.deleteIfExists(dosya); }
                finally { Files.deleteIfExists(dizin); }
            }
        } catch (IOException hata) {
            System.out.println("Dosya işlemi: " + hata.getClass().getSimpleName());
        }
    }
}
