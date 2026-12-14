import java.nio.file.Path;

public class YolTahmini {
    public static void main(String[] args) {
        Path temel = Path.of("donem", "2027");
        Path dosya = temel.resolve(Path.of("aktarim", "..", "notlar.csv")).normalize();
        System.out.println(dosya.getFileName());
        System.out.println(dosya.getParent().getFileName());
    }
}
