package tr.edu.universite.kayit.uygulama;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import tr.edu.universite.kayit.depo.TranskriptDeposu;

class KayitMenusuTest {
    private String oturum(String senaryo, Path dizin) throws IOException {
        KayitSistemi sistem = Uygulama.ornekSistem();
        TranskriptDeposu depo = new TranskriptDeposu(dizin, sistem.katalogHaritasi());
        ByteArrayOutputStream bayt = new ByteArrayOutputStream();
        PrintStream cikti = new PrintStream(bayt, true, StandardCharsets.UTF_8);
        new KayitMenusu(sistem, depo, new BufferedReader(new StringReader(senaryo)), cikti, true).calistir();
        return bayt.toString(StandardCharsets.UTF_8);
    }

    @Test
    void retSonrasiMenuCalismayaDevamEder(@TempDir Path dizin) throws IOException {
        String cikti = oturum("2\n20240001\nBLM101\n2\n20240001\nBLM101\n1\n0\n", dizin);
        assertTrue(cikti.contains("Kabul: BLM101 | toplam kredi: 4"));
        assertTrue(cikti.contains("Ret: BLM101 | ders zaten kayıtlı"));
        assertTrue(cikti.contains("MAT201 | Ayrık Matematik | Seçmeli | 4 kredi"));
    }

    @Test
    void hataliGirdiProgramiDurdurmaz(@TempDir Path dizin) throws IOException {
        String cikti = oturum("9\n3\n20240001\nBLM101\nseksen\n", dizin);
        assertTrue(cikti.contains("Geçersiz seçim: 9"));
        assertTrue(cikti.contains("Hata: Sayı bekleniyor: seksen"));
        assertTrue(cikti.endsWith("Güle güle." + System.lineSeparator()));
    }
}
