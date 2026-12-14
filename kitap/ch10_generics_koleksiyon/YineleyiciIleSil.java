import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

public class YineleyiciIleSil {
    public static void main(String[] args) {
        List<String> adaylar = new ArrayList<>(List.of("NYP101", "NYP102", "NYP103"));
        try {
            for (String kod : adaylar) {
                if (kod.equals("NYP101")) {
                    adaylar.add("NYP104");
                }
            }
        } catch (ConcurrentModificationException hata) {
            System.out.println(hata.getClass().getSimpleName());
        }

        Iterator<String> imlec = adaylar.iterator();
        while (imlec.hasNext()) {
            String kod = imlec.next();
            if (kod.equals("NYP102")) {
                imlec.remove();
            }
        }
        System.out.println("Kalan kodlar: " + adaylar);
    }
}
