import java.util.Arrays;

public class IstisnaliDonemKaydiLab {
    public static void main(String[] args) {
        DonemKaydi kayit = new DonemKaydi("20240001", 3, 10);
        KayitMasasi masa = new KayitMasasi(kayit);
        Ders[] adaylar = {
            new KatalogDersi("BLM205", 3),
            new KatalogDersi("BLM101", 4),
            new KatalogDersi("BLM101", 4),
            new KatalogDersi("MAT201", 4),
            new LaboratuvarliDers("BLM204", 2),
            new KatalogDersi("BLM110", 1)
        };
        for (Ders aday : adaylar) {
            masa.basvuruIsle(aday);
        }
        System.out.println("Bekleme listesi: " + masa.bekleyenleriYaz());
        System.out.println("Son kayıt: " + kayit.durum());
    }
}

final class KayitMasasi {
    private final DonemKaydi kayit;
    private final String[] bekleyenler = new String[4];
    private int bekleyenSayisi;

    KayitMasasi(DonemKaydi kayit) {
        this.kayit = kayit;
    }

    void basvuruIsle(Ders aday) {
        String onceki = kayit.durum();
        boolean kabul = false;
        try {
            kayit.dersEkle(aday);
            kabul = true;
            System.out.println(aday.getKod() + " kabul edildi.");
        } catch (KontenjanDoluException hata) {
            if (bekleyenSayisi < bekleyenler.length) {
                bekleyenler[bekleyenSayisi++] = hata.getDersKodu();
                System.out.println(hata.getDersKodu() + ": " + hata.getKontenjan()
                        + " derslik kontenjan dolu, bekleme listesine alındı.");
            } else {
                System.out.println(hata.getDersKodu() + ": Bekleme listesi de dolu.");
            }
        } catch (KrediSiniriAsildiException hata) {
            int kalan = hata.getSinir() - hata.getMevcutKredi();
            System.out.println(hata.getDersKodu() + ": " + hata.getIstenenKredi()
                    + " kredi isteniyor, " + kalan + " kredi kaldı. Aday dersten vazgeçilebilir.");
        } catch (YinelenenDersException hata) {
            System.out.println(hata.getDersKodu() + ": Zaten kayıtlı, istek yok sayıldı.");
        } catch (KayitReddiException hata) {
            System.out.println("Diğer kayıt reddi: " + hata.getMessage());
        }
        if (!kabul) {
            System.out.println("Ret sonrası kayıt aynı: " + onceki.equals(kayit.durum()));
        }
        System.out.println("Kayıt durumu: " + kayit.durum());
    }

    String bekleyenleriYaz() {
        return Arrays.toString(Arrays.copyOf(bekleyenler, bekleyenSayisi));
    }
}

final class DonemKaydi {
    private final String ogrenciNo;
    private final Ders[] dersler;
    private final int krediSiniri;
    private int dersSayisi;

    DonemKaydi(String ogrenciNo, int kontenjan, int krediSiniri) {
        if (ogrenciNo == null || !ogrenciNo.matches("[0-9]{8}")
                || kontenjan < 1 || krediSiniri < 1) {
            throw new IllegalArgumentException("Geçersiz dönem kaydı");
        }
        this.ogrenciNo = ogrenciNo;
        this.dersler = new Ders[kontenjan];
        this.krediSiniri = krediSiniri;
    }

    void dersEkle(Ders ders) throws KayitReddiException {
        if (ders == null) {
            throw new IllegalArgumentException("Eklenecek ders gerekli");
        }
        if (dersSayisi == dersler.length) {
            throw new KontenjanDoluException(ders.getKod(), dersler.length);
        }
        for (int i = 0; i < dersSayisi; i++) {
            if (dersler[i].getKod().equals(ders.getKod())) {
                throw new YinelenenDersException(ders.getKod());
            }
        }
        int mevcut = toplamKredi();
        int istenen = ders.krediHesapla();
        if (istenen > krediSiniri - mevcut) {
            throw new KrediSiniriAsildiException(ders.getKod(), mevcut, istenen, krediSiniri);
        }
        dersler[dersSayisi++] = ders;
    }

    private int toplamKredi() {
        int toplam = 0;
        for (int i = 0; i < dersSayisi; i++) {
            toplam += dersler[i].krediHesapla();
        }
        return toplam;
    }

    String durum() {
        String[] kodlar = new String[dersSayisi];
        for (int i = 0; i < dersSayisi; i++) {
            kodlar[i] = dersler[i].getKod();
        }
        return ogrenciNo + " — " + Arrays.toString(kodlar) + ", " + toplamKredi() + " kredi";
    }
}

abstract class Ders {
    private final String kod;
    private final int kredi;

    protected Ders(String kod, int kredi) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}") || kredi < 1 || kredi > 12) {
            throw new IllegalArgumentException("Geçersiz ders kodu veya kredi");
        }
        this.kod = kod;
        this.kredi = kredi;
    }

    public final String getKod() {
        return kod;
    }

    public int krediHesapla() {
        return kredi;
    }
}

final class KatalogDersi extends Ders {
    KatalogDersi(String kod, int kredi) {
        super(kod, kredi);
    }
}

final class LaboratuvarliDers extends Ders {
    LaboratuvarliDers(String kod, int kredi) {
        super(kod, kredi);
    }

    @Override
    public int krediHesapla() {
        return super.krediHesapla() + 1;
    }
}

class KayitReddiException extends Exception {
    private static final long serialVersionUID = 1L;
    private final String dersKodu;

    protected KayitReddiException(String dersKodu, String ileti) {
        super(ileti);
        this.dersKodu = dersKodu;
    }

    public final String getDersKodu() {
        return dersKodu;
    }
}

final class KontenjanDoluException extends KayitReddiException {
    private static final long serialVersionUID = 1L;
    private final int kontenjan;

    KontenjanDoluException(String kod, int kontenjan) {
        super(kod, "Kontenjan dolu");
        this.kontenjan = kontenjan;
    }

    public int getKontenjan() {
        return kontenjan;
    }
}

final class KrediSiniriAsildiException extends KayitReddiException {
    private static final long serialVersionUID = 1L;
    private final int mevcutKredi;
    private final int istenenKredi;
    private final int sinir;

    KrediSiniriAsildiException(String kod, int mevcutKredi, int istenenKredi, int sinir) {
        super(kod, "Kredi sınırı aşıldı");
        this.mevcutKredi = mevcutKredi;
        this.istenenKredi = istenenKredi;
        this.sinir = sinir;
    }

    public int getMevcutKredi() {
        return mevcutKredi;
    }

    public int getIstenenKredi() {
        return istenenKredi;
    }

    public int getSinir() {
        return sinir;
    }
}

final class YinelenenDersException extends KayitReddiException {
    private static final long serialVersionUID = 1L;

    YinelenenDersException(String kod) {
        super(kod, "Ders zaten kayıtlı");
    }
}
