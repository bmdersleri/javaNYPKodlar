package tr.edu.universite.kayit.notlar;

import java.util.List;
import tr.edu.universite.kayit.model.TranskriptSatiri;

public final class KrediAgirlikli implements NotHesaplama {
    @Override
    public double ortalama(List<TranskriptSatiri> satirlar) {
        int kredi = satirlar.stream().mapToInt(s -> s.ders().krediHesapla()).sum();
        return kredi == 0 ? 0.0 : satirlar.stream()
                .mapToDouble(s -> s.ders().krediHesapla() * s.harf().katsayi()).sum() / kredi;
    }
}
