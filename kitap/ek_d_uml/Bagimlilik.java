import java.util.List;

record Ders(String kod, int kredi) {}

final class KrediDenetcisi {
    boolean sigarMi(List<Ders> mevcut, Ders yeni, int sinir) {
        int toplam = yeni.kredi();
        for (Ders ders : mevcut) {
            toplam += ders.kredi();
        }
        return toplam <= sinir;
    }
}

final class KayitMasasi {
    String basvur(List<Ders> mevcut, Ders yeni) {
        KrediDenetcisi denetci = new KrediDenetcisi();
        if (denetci.sigarMi(mevcut, yeni, 6)) {
            return "Kabul: " + yeni.kod();
        }
        return "Ret: " + yeni.kod();
    }
}
