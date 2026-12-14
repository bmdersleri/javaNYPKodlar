public class DersSaatZinciri {
    public static void main(String[] args) {
        Ders kuram = new Ders("MAT201", 3);
        LaboratuvarliDers lab = new LaboratuvarliDers("BLM204", 3, 2);
        ProjeliLaboratuvarDersi proje = new ProjeliLaboratuvarDersi("BLM303", 3, 2, 4);
        System.out.println(kuram.getKod() + " — " + kuram.haftalikSaat() + " saat, " + kuram.krediHesapla() + " kredi");
        System.out.println(lab.getKod() + " — " + lab.haftalikSaat() + " saat, " + lab.krediHesapla() + " kredi");
        System.out.println(proje.getKod() + " — " + proje.haftalikSaat() + " saat, " + proje.krediHesapla() + " kredi");
    }
}

class Ders {
    private final String kod;
    private final int kuramSaati;
    Ders(String kod, int kuramSaati) { this.kod = kod; this.kuramSaati = kuramSaati; }
    public final String getKod() { return kod; }
    public int haftalikSaat() { return kuramSaati; }
    public int krediHesapla() { return (haftalikSaat() + 2) / 3; }
}

class LaboratuvarliDers extends Ders {
    private final int laboratuvarSaati;
    LaboratuvarliDers(String kod, int kuramSaati, int laboratuvarSaati) {
        super(kod, kuramSaati);
        this.laboratuvarSaati = laboratuvarSaati;
    }
    @Override
    public int haftalikSaat() { return super.haftalikSaat() + laboratuvarSaati; }
}

final class ProjeliLaboratuvarDersi extends LaboratuvarliDers {
    private final int projeSaati;
    ProjeliLaboratuvarDersi(String kod, int kuramSaati, int laboratuvarSaati, int projeSaati) {
        super(kod, kuramSaati, laboratuvarSaati);
        this.projeSaati = projeSaati;
    }
    @Override
    public int haftalikSaat() { return super.haftalikSaat() + projeSaati; }
}
