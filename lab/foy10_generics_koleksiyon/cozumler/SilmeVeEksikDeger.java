import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SilmeVeEksikDeger {
    public static void main(String[] args) {
        List<Integer> krediler = new ArrayList<>(List.of(3, 5, 4));
        System.out.println("İndeksten silinen: " + krediler.remove(1));
        System.out.println("Değeri 3 olan silindi mi? " + krediler.remove(Integer.valueOf(3)));
        System.out.println("Kalan: " + krediler);

        Map<String, Integer> kontenjan = new HashMap<>();
        kontenjan.put("NYP101", 0);
        try {
            int bos = kontenjan.get("NYP999");
            System.out.println(bos);
        } catch (NullPointerException hata) {
            System.out.println(hata.getClass().getSimpleName());
        }
        System.out.println("NYP999 tanımlı mı? " + kontenjan.containsKey("NYP999"));
        System.out.println("NYP101 boş yer: " + kontenjan.get("NYP101"));
    }
}
