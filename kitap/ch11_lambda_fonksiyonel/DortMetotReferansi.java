import java.util.ArrayList;
import java.util.Comparator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

public class DortMetotReferansi {
    public static void main(String[] args) {
        Comparator<Integer> sirala = Integer::compare;
        Comparator<Integer> acikSirala = (sol, sag) -> Integer.compare(sol, sag);
        Consumer<String> yaz = System.out::println;
        Consumer<String> acikYaz = metin -> System.out.println(metin);
        Function<Ders, String> kod = Ders::getKod;
        Function<Ders, String> acikKod = ders -> ders.getKod();
        Supplier<ArrayList<String>> liste = ArrayList::new;
        Supplier<ArrayList<String>> acikListe = () -> new ArrayList<>();
        Ders ders = new Ders("NYP101");
        yaz.accept(kod.apply(ders));
        acikYaz.accept(acikKod.apply(ders));
        System.out.println(sirala.compare(3, 5) == acikSirala.compare(3, 5));
        System.out.println(liste.get().size() == acikListe.get().size());
    }
}

final class Ders {
    private final String kod;
    Ders(String kod) { this.kod = kod; }
    String getKod() { return kod; }
}
