import java.nio.file.Path;

public class YolKapanmaz {
    static void adres() {
        try (Path dosya = Path.of("transkript.csv")) {
            System.out.println(dosya.getFileName());
        }
    }
}
