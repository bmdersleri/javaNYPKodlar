package tr.edu.universite.kayit.uygulama;

import java.io.BufferedReader;
import java.io.Console;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import tr.edu.universite.kayit.depo.TranskriptDeposu;
import tr.edu.universite.kayit.model.DersFabrikasi;
import tr.edu.universite.kayit.model.Donem;
import tr.edu.universite.kayit.model.Ogrenci;
import tr.edu.universite.kayit.model.OgretimUyesi;

public final class Uygulama {
    public static void main(String[] args) throws IOException {
        Path veriDizini = Path.of(args.length > 0 ? args[0] : "veri");
        KayitSistemi sistem = ornekSistem();
        TranskriptDeposu depo = new TranskriptDeposu(veriDizini, sistem.katalogHaritasi());
        for (String no : sistem.ogrenciNolari()) {
            TranskriptDeposu.Yukleme yukleme = depo.yukle(no);
            yukleme.hatalar().forEach(hata -> System.out.println(no + ".csv | " + hata));
            sistem.transkriptAyarla(no, yukleme.satirlar());
            if (!yukleme.satirlar().isEmpty())
                System.out.println(no + ": " + yukleme.satirlar().size() + " transkript satırı yüklendi");
        }
        Console konsol = System.console();
        boolean yankila = konsol == null || !konsol.isTerminal();
        var girdi = new BufferedReader(new InputStreamReader(System.in, StandardCharsets.UTF_8));
        new KayitMenusu(sistem, depo, girdi, System.out, yankila).calistir();
    }

    // Örnek veriler Bölüm 7-9'daki katalogdan alınmıştır
    static KayitSistemi ornekSistem() {
        KayitSistemi sistem = new KayitSistemi(Donem.GUZ);
        OgretimUyesi elif = new OgretimUyesi("Elif Cömert", "K201", "Doç. Dr.");
        sistem.ogretimUyesiEkle(elif);
        sistem.dersTanimla(DersFabrikasi.olustur("Z", "BLM101", "Programlama", 4, elif));
        sistem.dersTanimla(DersFabrikasi.olustur("Z", "BLM110", "Sayısal İlkeler", 1, null));
        sistem.dersTanimla(DersFabrikasi.olustur("L", "BLM204", "Nesneye Yönelik Programlama", 2, elif));
        sistem.dersTanimla(DersFabrikasi.olustur("S", "BLM205", "Bilgi Görselleştirme", 3, null));
        sistem.dersTanimla(DersFabrikasi.olustur("S", "MAT201", "Ayrık Matematik", 4, null));
        sistem.ogrenciEkle(new Ogrenci("Hatice Kırbaş", "K101", "20240001", 2), 3, 10);
        sistem.ogrenciEkle(new Ogrenci("Ahmet Çifci", "K102", "20240002", 1), 3, 10);
        return sistem;
    }
}
