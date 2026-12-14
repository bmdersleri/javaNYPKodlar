import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedList;
import java.util.List;
public class DiziliVeBagliListe {
    public static void main(String[] args) {
        List<String> basvurular = new ArrayList<>();
        basvurular.add("NYP102");
        basvurular.add("NYP101");
        basvurular.add("NYP102");
        yazdir(basvurular);
        System.out.println("İkinci başvuru: " + basvurular.get(1));
        List<String> bekleyenler = new LinkedList<>(basvurular);
        String siradaki = bekleyenler.removeFirst();
        System.out.println("İlk işlenen: " + siradaki);
        System.out.println("Kalan: " + bekleyenler);
        System.out.println("Başvurular: " + basvurular);
    }
    static void yazdir(Collection<String> kodlar) {
        for (String kod : kodlar) {
            System.out.println(kod);
        }
    }
}
