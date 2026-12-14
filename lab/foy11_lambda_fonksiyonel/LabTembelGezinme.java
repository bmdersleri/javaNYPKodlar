import java.util.List;
import java.util.stream.Stream;

public class LabTembelGezinme {
    public static void main(String[] args) {
        Stream<Integer> hat = List.of(2, 3, 5).stream()
                .filter(kredi -> kredi > 2)
                .peek(kredi -> System.out.println("Görülen: " + kredi))
                .map(kredi -> kredi * 10);
        System.out.println("Başlangıç");
        System.out.println(hat.toList());
    }
}
