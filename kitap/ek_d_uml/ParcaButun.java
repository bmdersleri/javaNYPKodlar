import java.util.ArrayList;
import java.util.List;

record Ders(String kod, int kredi) {}

final class Mufredat {
    private final List<Ders> dersler = new ArrayList<>();

    void ekle(Ders ders) {
        dersler.add(ders);
    }

    int dersSayisi() {
        return dersler.size();
    }
}

final class Transkript {
    private final List<NotSatiri> satirlar = new ArrayList<>();

    void notEkle(String dersKodu, String harfNotu) {
        satirlar.add(new NotSatiri(dersKodu, harfNotu));
    }

    List<String> satirMetinleri() {
        List<String> metinler = new ArrayList<>();
        for (NotSatiri satir : satirlar) {
            metinler.add(satir.dersKodu() + " " + satir.harfNotu());
        }
        return metinler;
    }

    private record NotSatiri(String dersKodu, String harfNotu) {}
}

public class ParcaButun {
    public static void main(String[] args) {
        Ders nyp = new Ders("NYP101", 4);
        Mufredat bilgisayar = new Mufredat();
        Mufredat yazilim = new Mufredat();
        bilgisayar.ekle(nyp);
        yazilim.ekle(nyp);

        Transkript transkript = new Transkript();
        transkript.notEkle("NYP101", "BA");
        transkript.notEkle("MAT101", "CB");

        System.out.println("Müfredatlardaki ders sayısı: "
                + bilgisayar.dersSayisi() + " / " + yazilim.dersSayisi());
        System.out.println("Transkript: " + transkript.satirMetinleri());
    }
}
