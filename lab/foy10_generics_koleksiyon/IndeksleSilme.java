import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class IndeksleSilme {
    public static void main(String[] args) {
        List<String> bekleyenler = new ArrayList<>(List.of("NYP101", "NYP102", "NYP103", "NYP104"));
        Set<String> dolu = Set.of("NYP101", "NYP102", "NYP104");
        for (int i = 0; i < bekleyenler.size(); i++) {
            if (dolu.contains(bekleyenler.get(i))) {
                bekleyenler.remove(i);
            }
        }
        System.out.println("Kalan: " + bekleyenler);
        System.out.println("Dolu NYP102 kaldı mı? " + bekleyenler.contains("NYP102"));
    }
}
