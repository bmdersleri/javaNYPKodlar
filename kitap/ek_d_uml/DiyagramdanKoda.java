import java.util.ArrayList;
import java.util.List;

interface KayitBildirimi {
    void bildir(String mesaj);
}

final class KonsolBildirimi implements KayitBildirimi {
    @Override
    public void bildir(String mesaj) {
        System.out.println(mesaj);
    }
}

abstract class Kisi {
    private final String ad;

    protected Kisi(String ad) {
        this.ad = ad;
    }

    public String getAd() {
        return ad;
    }

    public abstract String rol();
}

final class OgretimUyesi extends Kisi {
    private final String unvan;

    public OgretimUyesi(String ad, String unvan) {
        super(ad);
        this.unvan = unvan;
    }

    @Override
    public String rol() {
        return unvan + " " + getAd();
    }
}

final class Ders {
    private final String kod;
    private final int kredi;
    private OgretimUyesi dersiVeren;

    public Ders(String kod, int kredi) {
        this.kod = kod;
        this.kredi = kredi;
    }

    public String getKod() {
        return kod;
    }

    public int getKredi() {
        return kredi;
    }

    public void ata(OgretimUyesi uye) {
        dersiVeren = uye;
    }

    public String verenBilgisi() {
        return dersiVeren == null ? "atanmadı" : dersiVeren.rol();
    }
}

final class Ogrenci extends Kisi {
    public static final int AZAMI_KREDI = 6;
    private final String ogrenciNo;
    private final List<Ders> kayitliDersler = new ArrayList<>();

    public Ogrenci(String ad, String ogrenciNo) {
        super(ad);
        this.ogrenciNo = ogrenciNo;
    }

    @Override
    public String rol() {
        return "Öğrenci " + ogrenciNo;
    }

    public boolean kaydol(Ders ders) {
        if (toplamKredi() + ders.getKredi() > AZAMI_KREDI) {
            return false;
        }
        kayitliDersler.add(ders);
        return true;
    }

    public int toplamKredi() {
        int toplam = 0;
        for (Ders ders : kayitliDersler) {
            toplam += ders.getKredi();
        }
        return toplam;
    }
}

final class KayitMasasi {
    private final KayitBildirimi bildirim;

    public KayitMasasi(KayitBildirimi bildirim) {
        this.bildirim = bildirim;
    }

    public void basvur(Ogrenci ogrenci, Ders ders) {
        String sonuc = ogrenci.kaydol(ders) ? "Kabul" : "Ret";
        bildirim.bildir(sonuc + ": " + ogrenci.rol() + " -> " + ders.getKod()
                + " (" + ders.verenBilgisi() + ")");
    }
}

public class DiyagramdanKoda {
    public static void main(String[] args) {
        OgretimUyesi hoca = new OgretimUyesi("Meliha Çifci", "Dr.");
        Ders nyp = new Ders("NYP101", 4);
        Ders vya = new Ders("VYA201", 3);
        nyp.ata(hoca);

        Ogrenci hatice = new Ogrenci("Hatice Çifci", "20240001");
        KayitMasasi masa = new KayitMasasi(new KonsolBildirimi());
        masa.basvur(hatice, nyp);
        masa.basvur(hatice, vya);
        System.out.println("Toplam kredi: " + hatice.toplamKredi());
    }
}
