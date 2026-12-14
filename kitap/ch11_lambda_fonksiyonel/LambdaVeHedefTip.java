import java.util.Comparator;
import java.util.function.Function;
import java.util.function.Predicate;

public class LambdaVeHedefTip {
    public static void main(String[] args) {
        Comparator<Ders> krediSirasi =
                (sol, sag) -> Integer.compare(sag.getKredi(), sol.getKredi());
        Predicate<Ders> gecerli = ders -> ders.getKredi() > 0;
        Function<Ders, Boolean> gecerliDegeri = ders -> ders.getKredi() > 0;
        int altSinir = 4;
        Predicate<Ders> yuksekKredi = ders -> {
            int kredi = ders.getKredi();
            return kredi >= altSinir;
        };
        Ders ders = new Ders(5);
        System.out.println(krediSirasi.compare(ders, new Ders(3)));
        System.out.println(gecerli.test(ders));
        System.out.println(gecerliDegeri.apply(ders));
        System.out.println(yuksekKredi.test(ders));
    }
}

final class Ders {
    private final int kredi;
    Ders(int kredi) { this.kredi = kredi; }
    int getKredi() { return kredi; }
}
