public class DersPlaniHiyerarsisi {
    public static void main(String[] args) {
        Ders kuram = new Ders("MAT201", 3);
        LaboratuvarliDers lab = new LaboratuvarliDers("BLM204", 3, 2);
        ProjeliLaboratuvarDersi proje = new ProjeliLaboratuvarDersi("BLM303", 3, 2, 4);

        System.out.println(kuram.getKod() + " — " + kuram.haftalikSaat() + " saat, " + kuram.krediHesapla() + " kredi");
        System.out.println(lab.getKod() + " — " + lab.haftalikSaat() + " saat, " + lab.krediHesapla() + " kredi");
        System.out.println(proje.getKod() + " — " + proje.haftalikSaat() + " saat, " + proje.krediHesapla() + " kredi");

        try {
            new ProjeliLaboratuvarDersi("BLM304", 3, 2, 0);
        } catch (IllegalArgumentException hata) {
            System.out.println("Ders kurulamadı: " + hata.getMessage());
        }
        try {
            new ProjeliLaboratuvarDersi("BLM305", 3, 13, 4);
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

class LaboratuvarliDers extends Ders {
    private final int laboratuvarSaati;

    LaboratuvarliDers(String kod, int kuramSaati, int laboratuvarSaati) {
        super(kod, kuramSaati);
        this.laboratuvarSaati = saatiDogrula(laboratuvarSaati, "Laboratuvar");
        System.out.println("Laboratuvar hazır: " + kod);
    }

    @Override
    public int haftalikSaat() {
        return super.haftalikSaat() + laboratuvarSaati;
    }
}

final class ProjeliLaboratuvarDersi extends LaboratuvarliDers {
    private final int projeSaati;

    ProjeliLaboratuvarDersi(String kod, int kuramSaati, int laboratuvarSaati, int projeSaati) {
        super(kod, kuramSaati, laboratuvarSaati);
        this.projeSaati = saatiDogrula(projeSaati, "Proje");
        System.out.println("Proje hazır: " + kod);
    }

    @Override
    public int haftalikSaat() {
        return super.haftalikSaat() + projeSaati;
    }
}
