import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class YineleyiciyleBeklemeListesi {
    public static void main(String[] args) {
        Set<String> dolu = Set.of("NYP101", "NYP102", "NYP104");
        sinama(List.of("NYP101", "NYP102", "NYP103", "NYP104"), dolu);
        sinama(List.of("NYP101", "NYP102"), dolu);
        sinama(List.of("NYP103"), dolu);
        sinama(List.of(), dolu);
        sinama(List.of("NYP103", "NYP101", "NYP103"), dolu);
    }

    static void sinama(List<String> girdi, Set<String> dolu) {
        List<String> bekleyenler = new ArrayList<>(girdi);
        Iterator<String> imlec = bekleyenler.iterator();
        while (imlec.hasNext()) {
            String kod = imlec.next();
            if (dolu.contains(kod)) {
                imlec.remove();
            }
        }
        System.out.println(girdi + " | " + bekleyenler);
    }
}
