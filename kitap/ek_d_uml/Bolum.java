import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;

interface Raporlanabilir {
    String rapor();
}

final class OgretimUyesi {
    private final String ad;

    OgretimUyesi(String ad) {
        this.ad = ad;
    }

    String getAd() {
        return ad;
    }
}

final class Duyuru {
    private final String metin;

    Duyuru(String metin) {
        this.metin = metin;
    }

    String getMetin() {
        return metin;
    }
}

public final class Bolum implements Raporlanabilir {
    private static int bolumSayisi;
    private final String ad;
    private final List<OgretimUyesi> kadro = new ArrayList<>();
    private final List<Duyuru> duyurular = new ArrayList<>();

    public Bolum(String ad) {
        this.ad = ad;
        bolumSayisi++;
    }

    public void kadroyaEkle(OgretimUyesi uye) {
        kadro.add(uye);
    }

    public void duyuruYap(String metin) {
        duyurular.add(new Duyuru(metin));
    }

    @Override
    public String rapor() {
        return ad + ": " + kadro.size() + " öğretim üyesi, " + duyurular.size() + " duyuru";
    }

    public void yazdir(PrintStream cikis) {
        cikis.println(rapor());
    }

    public static int getBolumSayisi() {
        return bolumSayisi;
    }
}
