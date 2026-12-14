package tr.edu.universite.kayit.model;

public final class Ogrenci {
    private final String numara;

    public Ogrenci(String numara) {
        this.numara = NumaraKurali.dogrula(numara);
    }

    public String getNumara() {
        return numara;
    }
}

final class NumaraKurali {
    static String dogrula(String numara) {
        if (numara == null || numara.isBlank()) {
            throw new IllegalArgumentException("Öğrenci numarası boş olamaz");
        }
        return numara;
    }
}
