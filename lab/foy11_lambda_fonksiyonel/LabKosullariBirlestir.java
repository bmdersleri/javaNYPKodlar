import java.util.List;
import java.util.function.Predicate;

public class LabKosullariBirlestir {
    public static void main(String[] args) {
        Predicate<Integer> enAzUc = kredi -> kredi >= 3;
        Predicate<Integer> cift = kredi -> kredi % 2 == 0;
        List<Integer> krediler = List.of(2, 3, 4, 5, 6);
        System.out.println(krediler.stream().filter(enAzUc.and(cift.negate())).toList());
    }
}
