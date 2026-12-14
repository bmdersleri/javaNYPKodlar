import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

public class DersKatalogu {
    public static void main(String[] args) {
        Map<String, String> katalog = new HashMap<>();
        katalog.put("NYP102", "Programlama");
        katalog.put("NYP101", "Algoritmalar");
        String eski = katalog.put("NYP102", "Nesneye Yönelik Programlama");
        System.out.println("Önceki ad: " + eski);
        System.out.println("NYP103 yok mu? " + (katalog.get("NYP103") == null));
        System.out.println("NYP101 var mı? " + katalog.containsKey("NYP101"));
        System.out.println(katalog.getOrDefault("NYP103", "Ders bulunamadı"));

        Map<String, String> sirali = new TreeMap<>(katalog);
        System.out.println("Kodlar: " + sirali.keySet());
        System.out.println("Adlar: " + sirali.values());
        for (Map.Entry<String, String> esleme : sirali.entrySet()) {
            System.out.println(esleme.getKey() + " = " + esleme.getValue());
        }
    }
}
