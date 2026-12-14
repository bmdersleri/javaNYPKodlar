import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.nio.file.StandardOpenOption;

public class CiftKayit {
    public static void main(String[] args) {
        try {
            Path dizin = Files.createTempDirectory("jnyp-");
            Path dosya = dizin.resolve("transkript.csv");
            try {
                String baslik = "kod;ad;kredi;bosYer";
                String metin = String.join("\n", List.of(baslik,
                        "NYP101;Yazılım;4;0", "NYP103;Veri Yapıları;5;3", "NYP105;Ağlar;2;0")) + "\n";
                for (int kayit = 0; kayit < 2; kayit++) {
                    Files.writeString(dosya, metin, StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
                }
                List<String> satirlar = Files.readAllLines(dosya, StandardCharsets.UTF_8);
                long veri = satirlar.stream().filter(s -> !s.equals(baslik)).count();
                long baslikSayisi = satirlar.stream().filter(baslik::equals).count();
                System.out.println("Başlık sayısı: " + baslikSayisi);
                System.out.println("Veri kaydı: " + veri);
                System.out.println(veri == 3 ? "GEÇTİ: kayıt sayısı"
                        : "KALDI: kayıt sayısı (beklenen=3, gerçek=" + veri + ")");
            } finally {
                try { Files.deleteIfExists(dosya); }
                finally { Files.deleteIfExists(dizin); }
            }
        } catch (IOException hata) {
            System.out.println("Dosya işlemi: " + hata.getClass().getSimpleName());
        }
    }
}
