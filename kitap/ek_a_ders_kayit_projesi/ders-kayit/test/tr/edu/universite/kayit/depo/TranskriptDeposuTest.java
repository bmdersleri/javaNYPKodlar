package tr.edu.universite.kayit.depo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tr.edu.universite.kayit.model.Ders;
import tr.edu.universite.kayit.model.Donem;
import tr.edu.universite.kayit.model.HarfNotu;
import tr.edu.universite.kayit.model.SecmeliDers;
import tr.edu.universite.kayit.model.TranskriptSatiri;
import tr.edu.universite.kayit.model.ZorunluDers;

class TranskriptDeposuTest {
    private final Ders programlama = new ZorunluDers("BLM101", "Programlama", 4, null);
    private final Ders gorsellestirme = new SecmeliDers("BLM205", "Bilgi Görselleştirme", 3, null);
    private final Map<String, Ders> katalog = Map.of("BLM101", programlama, "BLM205", gorsellestirme);

    @Test
    void kaydedilenTranskriptAyniSiraylaGeriGelir(@TempDir Path dizin) throws IOException {
        TranskriptDeposu depo = new TranskriptDeposu(dizin, katalog);
        List<TranskriptSatiri> ilk = List.of(
                new TranskriptSatiri(Donem.GUZ, programlama, HarfNotu.AA),
                new TranskriptSatiri(Donem.BAHAR, gorsellestirme, HarfNotu.FF));
        depo.kaydet("20240001", ilk);
        TranskriptDeposu.Yukleme sonuc = depo.yukle("20240001");
        assertEquals(ilk, sonuc.satirlar());
        assertEquals(List.of(), sonuc.hatalar());
    }

    @Test
    void katalogdaOlmayanDersSatirNumarasiylaReddedilir() {
        TranskriptDeposu depo = new TranskriptDeposu(Path.of("kullanilmaz"), katalog);
        GecersizNotSatiriException hata = assertThrows(GecersizNotSatiriException.class,
                () -> depo.satirdanOku("BAHAR;BLM999;AA", 5));
        assertEquals("Satır 5: katalogda olmayan ders BLM999", hata.getMessage());
    }
}
