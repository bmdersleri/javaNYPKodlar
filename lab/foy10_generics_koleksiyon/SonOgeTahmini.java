import java.util.List;

public class SonOgeTahmini {
    static <T> T sonOge(List<T> liste) {
        if (liste.isEmpty()) { throw new IllegalArgumentException("Liste boş"); }
        return liste.get(liste.size() - 1);
    }

    public static void main(String[] args) {
        String kod = sonOge(List.of("NYP102", "NYP101", "NYP103"));
        int kredi = sonOge(List.of(4, 2));
        System.out.println("Son kod: " + kod);
        System.out.println("Son kredi: " + kredi);
        System.out.println("Tek kod: " + sonOge(List.of("NYP104")));
        try {
            sonOge(List.<Integer>of());
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getMessage());
        }
    }
}
