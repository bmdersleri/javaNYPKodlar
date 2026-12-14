public class OzelDonusDegeri {
    public static void main(String[] args) {
        EskiDonemKaydi kayit = new EskiDonemKaydi();
        System.out.println("İlk kayıt sonucu: " + kayit.dersEkle(new Ders("BLM101", 4)));
        System.out.println("Yinelenen kod: " + kayit.dersEkle(new Ders("BLM101", 4)));
        System.out.println("Kredi sınırı: " + kayit.dersEkle(new Ders("MAT201", 5)));
        System.out.println("İkinci kayıt sonucu: " + kayit.dersEkle(new Ders("BLM204", 2)));

        int sonuc = kayit.dersEkle(new Ders("BLM220", 1));
        int digerMasaninDersSayisi = 3;
        System.out.println("Kontenjan dönüşü: " + sonuc);
        System.out.println("Denetlenmeyen masalar toplamı: " + (digerMasaninDersSayisi + sonuc));

        Ders bulunan = kayit.dersBul("BLM999");
        System.out.println("Kredi raporu hazırlanıyor.");
        try {
            System.out.println("Bulunan kredi: " + bulunan.krediHesapla());
        } catch (NullPointerException hata) {
            System.out.println("Rapor hatası türü: " + hata.getClass().getSimpleName());
        }
    }
}

final class EskiDonemKaydi {
    private final Ders[] dersler = new Ders[2];
    private int dersSayisi;

    int dersEkle(Ders d) {
        if (dersSayisi == dersler.length) {
            return -1;
        }
        if (dersBul(d.getKod()) != null) {
            return -2;
        }
        int toplam = d.krediHesapla();
        for (int i = 0; i < dersSayisi; i++) {
            toplam += dersler[i].krediHesapla();
        }
        if (toplam > 8) {
            return -3;
        }
        dersler[dersSayisi++] = d;
        return dersSayisi;
    }

    Ders dersBul(String kod) {
        for (int i = 0; i < dersSayisi; i++) {
            if (dersler[i].getKod().equals(kod)) {
                return dersler[i];
            }
        }
        return null;
    }
}

final class Ders {
    private final String kod;
    private final int kredi;

    Ders(String kod, int kredi) {
        this.kod = kod;
        this.kredi = kredi;
    }

    String getKod() { return kod; }
    int krediHesapla() { return kredi; }
}
