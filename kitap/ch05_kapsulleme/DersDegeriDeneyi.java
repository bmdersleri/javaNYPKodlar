public class DersDegeriDeneyi {
    public static void main(String[] args) {
        DersDegeri ilk = new DersDegeri("BLM204", 4);
        DersDegeri yeni = ilk.krediyle(5);
        System.out.println("Önceki kredi: " + ilk.getKredi());
        System.out.println("Önerilen kredi: " + yeni.getKredi());
        System.out.println("Ders kodu: " + yeni.getKod());
        System.out.println("Aynı nesne: " + (ilk == yeni));
    }
}

final class DersDegeri {
    private final String kod;
    private final int kredi;

    DersDegeri(String kod, int kredi) {
        if (kod == null || kod.isBlank() || kredi < 1 || kredi > 10) {
            throw new IllegalArgumentException("Geçersiz ders bilgisi");
        }
        this.kod = kod;
        this.kredi = kredi;
    }

    String getKod() { return kod; }
    int getKredi() { return kredi; }
    DersDegeri krediyle(int kredi) { return new DersDegeri(kod, kredi); }
}
