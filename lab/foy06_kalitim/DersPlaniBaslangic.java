public class DersPlaniBaslangic {
    public static void main(String[] args) {
        Ders kuram = new Ders("MAT201", 3);
        System.out.println(kuram.getKod() + " — " + kuram.haftalikSaat() + " saat, " + kuram.krediHesapla() + " kredi");
        try {
            new Ders("MAT202", 0);
        } catch (IllegalArgumentException hata) {
            System.out.println("Ders kurulamadı: " + hata.getMessage());
        }
    }
}

class Ders {
    private final String kod;
    private final int kuramSaati;

    Ders(String kod, int kuramSaati) {
        if (kod == null || !kod.matches("[A-Z]{3}[0-9]{3}")) {
            throw new IllegalArgumentException("Geçersiz ders kodu");
        }
        this.kod = kod;
        this.kuramSaati = saatiDogrula(kuramSaati, "Kuram");
        System.out.println("Ders kuramı hazır: " + kod);
    }

    public final String getKod() {
        return kod;
    }

    protected final int saatiDogrula(int saat, String tur) {
        if (saat < 1 || saat > 12) {
            throw new IllegalArgumentException(tur + " saati 1 ile 12 arasında olmalı");
        }
        return saat;
    }

    public int haftalikSaat() {
        return kuramSaati;
    }

    public int krediHesapla() {
        return (haftalikSaat() + 2) / 3;
    }
}
