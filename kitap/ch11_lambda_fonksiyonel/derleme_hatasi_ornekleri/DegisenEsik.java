import java.util.function.Predicate;

public class DegisenEsik {
    public static void main(String[] args) {
        int altSinir = 4;
        Predicate<Integer> gecerli = kredi -> kredi >= altSinir;
        altSinir++;
    }
}
