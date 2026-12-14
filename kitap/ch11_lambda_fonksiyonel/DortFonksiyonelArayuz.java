import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class DortFonksiyonelArayuz {
    public static void main(String[] args) {
        Predicate<Ders> uygun = ders -> ders.getBosYer() > 0;
        Function<Ders, String> kod = ders -> ders.getKod();
        Consumer<Ders> yaz = ders -> System.out.println(ders.getKod());
        Supplier<Ders> varsayilan = () -> new Ders("NYP101", 2);
        Ders ders = varsayilan.get();
        Predicate<Ders> giris = aday -> aday.getKod().startsWith("NYP1");
        System.out.println(uygun.and(giris).test(ders));
        System.out.println(uygun.negate().test(ders));
        System.out.println(kod.andThen(String::length).apply(ders));
        yaz.accept(ders);
    }
}

final class Ders {
    private final String kod;
    private final int bosYer;
    Ders(String kod, int bosYer) { this.kod = kod; this.bosYer = bosYer; }
    String getKod() { return kod; }
    int getBosYer() { return bosYer; }
}
