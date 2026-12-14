import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class TranskriptDeposuTest {
    @Test
    void turkceAlanGidisDonusteKorunur() throws GecersizNotSatiriException {
        TranskriptSatiri beklenen = new TranskriptSatiri(Donem.GUZ,
                new Ders("NYP101", "Yazılım", 4), HarfNotu.AA);
        String satir = TranskriptDeposu.satiraCevir(beklenen);
        TranskriptSatiri gercek = TranskriptDeposu.satirdanOku(satir, 2);
        assertEquals(beklenen, gercek);
    }

    @Test
    void bozukKrediSatirNumarasiylaReddedilir() {
        GecersizNotSatiriException hata = assertThrows(GecersizNotSatiriException.class,
                () -> TranskriptDeposu.satirdanOku("BAHAR;NYP102;Algoritmalar;uc;CB", 6));
        assertEquals("Satır 6: kredi tamsayı olmalı", hata.getMessage());
    }
}
