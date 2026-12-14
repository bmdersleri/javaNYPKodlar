import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class KatalogDeposuTest {
    @Test
    void dersGidisDonusteKorunur() {
        Ders beklenen = new Ders("NYP103", "Veri Yapıları", 5, 3);
        assertEquals(beklenen, KatalogDeposu.satirdanOku(KatalogDeposu.satiraCevir(beklenen)));
    }

    @Test
    void eksikAlanReddedilir() {
        IllegalArgumentException hata = assertThrows(IllegalArgumentException.class,
                () -> KatalogDeposu.satirdanOku("NYP101;Yazılım;4"));
        assertEquals("Dört dolu alan bekleniyor.", hata.getMessage());
    }

    @Test
    void sayiOlmayanKrediReddedilir() {
        assertThrows(IllegalArgumentException.class,
                () -> KatalogDeposu.satirdanOku("NYP102;Algoritmalar;uc;1"));
    }
}
