import java.util.Arrays;

public class NotDokumuAktarimi {
    static NotKaydi satirOku(String metin, int satir) throws GecersizNotSatiriException {
        String[] alanlar = metin.split(";", -1);
        if (alanlar.length != 3) {
            throw new GecersizNotSatiriException(satir, "Üç alan bekleniyor");
        }
        String ogrenciNo = alanlar[0].strip();
        String dersKodu = alanlar[1].strip();
        if (!ogrenciNo.matches("[0-9]{8}")) {
            throw new GecersizNotSatiriException(satir, "Öğrenci numarası sekiz rakam olmalı");
        }
        if (!dersKodu.equals("BLM101") && !dersKodu.equals("BLM204")) {
            throw new GecersizNotSatiriException(satir, "Bilinmeyen ders kodu: " + dersKodu);
        }

        int puan;
        try {
            puan = Integer.parseInt(alanlar[2].strip());
        } catch (NumberFormatException neden) {
            throw new GecersizNotSatiriException(satir, "Puan tamsayı olmalı", neden);
        }
        if (puan < 0 || puan > 100) {
            throw new GecersizNotSatiriException(satir, "Puan 0 ile 100 arasında olmalı");
        }
        return new NotKaydi(ogrenciNo, dersKodu, puan);
    }

    public static void main(String[] args) {
        String[] satirlar = {
            "20240001;BLM101;84",
            "20240002;BLM101",
            "20240003;BLM204;seksen",
            "20240004;BLM204;101",
            "20240005;MAT999;90",
            "20240006;BLM204;0"
        };
        int reddedilen = 0;
        NotKaydi[] kaydedilenler;
        try (NotOturumu oturum = new NotOturumu(satirlar.length)) {
            for (int i = 0; i < satirlar.length; i++) {
                try {
                    oturum.ekle(satirOku(satirlar[i], i + 1));
                } catch (GecersizNotSatiriException hata) {
                    reddedilen++;
                    System.out.println("Satır " + hata.getSatir() + " reddedildi: " + hata.getMessage());
                    Throwable neden = hata.getCause();
                    if (neden != null) {
                        System.out.println("Neden: " + neden.getClass().getSimpleName());
                    }
                }
            }
            kaydedilenler = oturum.kayitlariKopyala();
        }

        for (NotKaydi kayit : kaydedilenler) {
            System.out.println("İçe aktarıldı: " + kayit.satir());
        }
        System.out.println("İçe aktarılan: " + kaydedilenler.length + ", reddedilen: " + reddedilen);
    }
}

final class NotKaydi {
    private final String ogrenciNo;
    private final String dersKodu;
    private final int puan;

    NotKaydi(String ogrenciNo, String dersKodu, int puan) {
        this.ogrenciNo = ogrenciNo;
        this.dersKodu = dersKodu;
        this.puan = puan;
    }

    String satir() {
        return ogrenciNo + " — " + dersKodu + ": " + puan;
    }
}

final class NotOturumu implements AutoCloseable {
    private final NotKaydi[] kayitlar;
    private int sayi;
    private boolean acik = true;

    NotOturumu(int kapasite) {
        this.kayitlar = new NotKaydi[kapasite];
        System.out.println("Not oturumu açıldı.");
    }

    void ekle(NotKaydi kayit) {
        if (!acik) {
            throw new IllegalStateException("Not oturumu kapalı");
        }
        kayitlar[sayi++] = kayit;
    }

    NotKaydi[] kayitlariKopyala() {
        return Arrays.copyOf(kayitlar, sayi);
    }

    @Override
    public void close() {
        if (acik) {
            acik = false;
            System.out.println("Not oturumu kapandı.");
        }
    }
}

final class GecersizNotSatiriException extends Exception {
    private static final long serialVersionUID = 1L;
    private final int satir;

    GecersizNotSatiriException(int satir, String ileti) {
        this(satir, ileti, null);
    }

    GecersizNotSatiriException(int satir, String ileti, Throwable neden) {
        super(ileti, neden);
        this.satir = satir;
    }

    int getSatir() {
        return satir;
    }
}
