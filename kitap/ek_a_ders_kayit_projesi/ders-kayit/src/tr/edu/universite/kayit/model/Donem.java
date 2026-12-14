package tr.edu.universite.kayit.model;

public enum Donem {
    GUZ("Güz"), BAHAR("Bahar");

    private final String etiket;

    Donem(String etiket) { this.etiket = etiket; }

    public String etiket() { return etiket; }
}
