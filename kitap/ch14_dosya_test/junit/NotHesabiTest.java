import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;

class NotHesabiTest {
    @Test
    void kesirliOrtalamaKorunur() {
        int[] puanlar = {80, 85};
        double gercek = NotHesabi.ortalama(puanlar);
        assertEquals(82.5, gercek, 1e-9);
    }

    @Test
    void tekPuanAynenDoner() {
        assertEquals(90.0, NotHesabi.ortalama(new int[]{90}), 1e-9);
    }

    @Test
    void bosListeReddedilir() {
        IllegalArgumentException hata = assertThrows(IllegalArgumentException.class,
                () -> NotHesabi.ortalama(new int[0]));
        assertEquals("Puan yok.", hata.getMessage());
    }
}
