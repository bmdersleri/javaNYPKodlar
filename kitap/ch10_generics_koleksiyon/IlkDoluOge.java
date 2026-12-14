import java.util.List;

public class IlkDoluOge {
    public static void main(String[] args) {
        List<String> kodlar = List.of("NYP101", "NYP102");
        List<Integer> krediler = List.of(3, 4);
        String kod = ilkOge(kodlar);
        int kredi = ilkOge(krediler);
        System.out.println("İlk kod: " + kod);
        System.out.println("İlk kredi: " + kredi);
    }

    static <T> T ilkOge(List<T> liste) {
        if (liste.isEmpty()) {
            throw new IllegalArgumentException("Liste boş");
        }
        return liste.get(0);
    }
}
