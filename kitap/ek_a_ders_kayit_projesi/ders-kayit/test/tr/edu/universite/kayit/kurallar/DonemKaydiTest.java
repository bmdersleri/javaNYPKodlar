package tr.edu.universite.kayit.kurallar;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;
import tr.edu.universite.kayit.model.LaboratuvarliDers;
import tr.edu.universite.kayit.model.SecmeliDers;
import tr.edu.universite.kayit.model.ZorunluDers;

class DonemKaydiTest {
    @Test
    void laboratuvarliDersBirKrediEkler() throws KayitReddiException {
        DonemKaydi kayit = new DonemKaydi(3, 10);
        kayit.dersEkle(new ZorunluDers("BLM101", "Programlama", 4, null));
        assertEquals(7, kayit.dersEkle(new LaboratuvarliDers("BLM204", "Nesneye Yönelik Programlama", 2, null)));
    }

    @Test
    void ayniKodFarkliTurdeOlsaDaReddedilir() throws KayitReddiException {
        DonemKaydi kayit = new DonemKaydi(3, 10);
        kayit.dersEkle(new ZorunluDers("BLM101", "Programlama", 4, null));
        assertThrows(YinelenenDersException.class,
                () -> kayit.dersEkle(new SecmeliDers("BLM101", "Programlama", 4, null)));
        assertEquals(4, kayit.toplamKredi());
    }

    @Test
    void krediReddiKalanKrediyiBildirir() throws KayitReddiException {
        DonemKaydi kayit = new DonemKaydi(3, 10);
        kayit.dersEkle(new SecmeliDers("BLM205", "Bilgi Görselleştirme", 3, null));
        kayit.dersEkle(new ZorunluDers("BLM101", "Programlama", 4, null));
        KrediSiniriAsildiException hata = assertThrows(KrediSiniriAsildiException.class,
                () -> kayit.dersEkle(new SecmeliDers("MAT201", "Ayrık Matematik", 4, null)));
        assertEquals("4 kredi isteniyor, 3 kredi kaldı", hata.getMessage());
    }

    @Test
    void kontenjanKredidenOnceDenetlenir() throws KayitReddiException {
        DonemKaydi kayit = new DonemKaydi(1, 10);
        kayit.dersEkle(new ZorunluDers("BLM101", "Programlama", 4, null));
        assertThrows(KontenjanDoluException.class,
                () -> kayit.dersEkle(new SecmeliDers("MAT201", "Ayrık Matematik", 12, null)));
    }
}
