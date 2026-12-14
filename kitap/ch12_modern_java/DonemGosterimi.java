enum Donem {
    GUZ("Güz"), BAHAR("Bahar");

    private final String etiket;

    Donem(String etiket) {
        this.etiket = etiket;
    }

    String etiket() { return etiket; }
}

public class DonemGosterimi {
    public static void main(String[] args) {
        Donem donem = Donem.GUZ;
        String aylar = switch (donem) {
            case GUZ -> "Eylül–Ocak";
            case BAHAR -> "Şubat–Haziran";
        };
        System.out.println(donem.etiket() + ": " + aylar);
    }
}
