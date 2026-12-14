import java.util.List;

record Ders(String kod, String ad, int kredi) {}
interface KayitDinleyicisi { void kayitDegisti(Ders ders); }

final class DonemKaydi {
    private int toplam;
    boolean dersEkle(Ders ders) {
        if (ders.kredi() > 6 - toplam) { return false; }
        toplam += ders.kredi();
        return true;
    }
    int toplamKredi() { return toplam; }
}
final class KrediSayaci implements KayitDinleyicisi {
    private int toplam;
    public void kayitDegisti(Ders ders) { toplam += ders.kredi(); }
    int toplamKredi() { return toplam; }
}
final class KayitMasasi {
    private final DonemKaydi kayit;
    private final List<KayitDinleyicisi> dinleyiciler;

    KayitMasasi(DonemKaydi kayit, List<KayitDinleyicisi> dinleyiciler) {
        this.kayit = kayit;
        this.dinleyiciler = List.copyOf(dinleyiciler);
    }

    void basvur(Ders ders) {
        if (!kayit.dersEkle(ders)) {
            System.out.println("Ret: " + ders.kod());
            return;
        }
        bildir(ders);
    }

    private void bildir(Ders ders) {
        for (KayitDinleyicisi d : dinleyiciler) { d.kayitDegisti(ders); }
    }
}

public class ZamanindaBildirim {
    public static void main(String[] args) {
        DonemKaydi kayit = new DonemKaydi();
        KrediSayaci sayac = new KrediSayaci();
        KayitMasasi masa = new KayitMasasi(kayit, List.of(
                ders -> System.out.println("Kabul: " + ders.kod()), sayac));
        masa.basvur(new Ders("NYP101", "Yazılım", 4));
        masa.basvur(new Ders("NYP103", "Veri Yapıları", 5));
        System.out.println("Kayıt kredisi: " + kayit.toplamKredi());
        System.out.println("Sayaç kredisi: " + sayac.toplamKredi());
    }
}
