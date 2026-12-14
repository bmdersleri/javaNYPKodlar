import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.NoSuchFileException;

public class YakalamaSirasi {
    static void oku(Path dosya) {
        try {
            Files.readString(dosya, StandardCharsets.UTF_8);
        } catch (IOException hata) {
            System.out.println("Okuma başarısız.");
        } catch (NoSuchFileException hata) {
            System.out.println("Dosya bulunamadı.");
        }
    }
}
