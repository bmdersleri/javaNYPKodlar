import java.util.function.Function;
import java.util.function.Predicate;

public class LabHedefTip {
    public static void main(String[] args) {
        Predicate<Integer> kosul = kredi -> kredi >= 4;
        Function<Integer, Boolean> deger = kredi -> kredi >= 4;
        System.out.println(kosul.test(3));
        System.out.println(deger.apply(4));
    }
}
