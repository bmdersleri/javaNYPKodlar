import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class BildirilmeyenOkuma {
    static String oku(Path dosya) {
        return Files.readString(dosya, StandardCharsets.UTF_8);
    }
}
