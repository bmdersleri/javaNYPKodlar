import java.util.Locale;

final class NotHesabi {
    static double ortalama(int[] puanlar) {
        if (puanlar.length == 0) { throw new IllegalArgumentException("Puan yok."); }
        long toplam = 0;
        for (int puan : puanlar) { toplam += puan; }
        return (double) toplam / puanlar.length;
    }
}

interface Calistirilabilir { void calistir() throws Exception; }

final class Denetim {
    private int dogru, toplam;
    void esitMi(String ad, Object beklenen, Object gercek) {
        if (java.util.Objects.equals(beklenen, gercek)) { yaz(ad, true, ""); }
        else { yaz(ad, false, " (beklenen=" + beklenen + ", gerçek=" + gercek + ")"); }
    }
    void hataBekle(String ad, Class<? extends Exception> tur, Calistirilabilir is) {
        try { is.calistir(); }
        catch (Exception hata) { esitMi(ad, tur.getSimpleName(), hata.getClass().getSimpleName()); return; }
        esitMi(ad, tur.getSimpleName(), "istisna yok");
    }
    private void yaz(String ad, boolean gecti, String ayrinti) {
        toplam++;
        if (gecti) { dogru++; }
        System.out.println((gecti ? "GEÇTİ: " : "KALDI: ") + ad + ayrinti);
    }
    void sonuc() { System.out.println("Sonuç: " + dogru + "/" + toplam); }
}

public class OrtalamaDenetimleri {
    public static void main(String[] args) {
        Denetim d = new Denetim();
        d.esitMi("eski, tam bölüm", "85,00", metin((80 + 90) / 2));
        d.esitMi("eski, kesirli bölüm", "82,50", metin((80 + 85) / 2));
        d.esitMi("yeni, kesirli bölüm", "82,50", metin(NotHesabi.ortalama(new int[]{80, 85})));
        d.esitMi("tek puan", "90,00", metin(NotHesabi.ortalama(new int[]{90})));
        d.hataBekle("boş puan listesi", IllegalArgumentException.class, () -> NotHesabi.ortalama(new int[0]));
        d.sonuc();
    }
    static String metin(double puan) {
        return String.format(Locale.forLanguageTag("tr-TR"), "%.2f", puan);
    }
}
