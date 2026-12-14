import java.util.Locale;

final class Denetim {
    private int dogru, toplam;
    void esitMi(String ad, Object beklenen, Object gercek) {
        toplam++;
        boolean gecti = java.util.Objects.equals(beklenen, gercek);
        if (gecti) { dogru++; }
        String ayrinti = gecti ? "" : " (beklenen=" + beklenen + ", gerçek=" + gercek + ")";
        System.out.println((gecti ? "GEÇTİ: " : "KALDI: ") + ad + ayrinti);
    }
    void sonuc() { System.out.println("Sonuç: " + dogru + "/" + toplam); }
}

public class DenetimTahmini {
    public static void main(String[] args) {
        Denetim d = new Denetim();
        d.esitMi("tam bölüm", "85,00", String.format(Locale.forLanguageTag("tr-TR"), "%.2f", (double) ((80 + 90) / 2)));
        d.esitMi("kesirli bölüm", "82,50", String.format(Locale.forLanguageTag("tr-TR"), "%.2f", (double) ((80 + 85) / 2)));
        d.sonuc();
    }
}
