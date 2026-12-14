import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
public class BasvuruGorunumleri {
    public static void main(String[] args) {
        List<String> basvurular = new ArrayList<>(List.of("NYP102", "NYP101", "NYP102", "NYP103"));
        Set<String> kodlar = new HashSet<>(basvurular);
        Map<String, Integer> sayilar = new TreeMap<>();
        for (String kod : basvurular) {
            sayilar.put(kod, sayilar.getOrDefault(kod, 0) + 1);
        }
        System.out.println("Başvuru sırası: " + basvurular);
        System.out.println("Farklı kod sayısı: " + kodlar.size());
        System.out.println("Kod başına başvuru: " + sayilar);
        List<String> sabitListe = List.of("NYP101", "NYP102");
        Set<String> sabitKume = Set.of("NYP101", "NYP102");
        Map<String, Integer> sabitEslem = Map.of("NYP101", 30, "NYP102", 20);
        System.out.println("Kod tanımlı mı? " + sabitKume.contains("NYP101"));
        System.out.println("Kontenjan: " + sabitEslem.get("NYP101"));
        try {
            sabitListe.add("NYP103");
        } catch (UnsupportedOperationException hata) {
            System.out.println(hata.getClass().getSimpleName());
        }
    }
}
