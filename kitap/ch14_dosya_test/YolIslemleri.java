import java.nio.file.Path;

public class YolIslemleri {
    public static void main(String[] args) {
        Path temel = Path.of("donem", "2027");
        Path dosya = temel.resolve(Path.of("gecici", "..", "transkript.csv")).normalize();
        System.out.println(dosya.getFileName());
        System.out.println(dosya.getParent().getFileName());
    }
}
