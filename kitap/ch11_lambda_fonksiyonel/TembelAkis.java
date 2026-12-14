import java.util.List;
import java.util.stream.Stream;

public class TembelAkis {
    public static void main(String[] args) {
        Stream<Integer> hat = List.of(2, 4, 6).stream()
                .filter(kredi -> {
                    System.out.println("Sınama: " + kredi);
                    return kredi > 3;
                })
                .map(kredi -> {
                    System.out.println("Dönüşüm: " + kredi);
                    return kredi * 2;
                });
        System.out.println("Hat kuruldu.");
        System.out.println(hat.toList());
        try {
            hat.count();
        } catch (IllegalStateException hata) {
            System.out.println(hata.getClass().getSimpleName());
        }
    }
}
