import java.util.Arrays;

public class DersPlaniKopyasi {
    public static void main(String[] args) {
        PlanDersi[] giris = {new PlanDersi("BLM204"), new PlanDersi("MAT201")};
        DersPlani plan = new DersPlani(giris);
        giris[0] = new PlanDersi("FIZ201");
        PlanDersi[] rapor = plan.dersleriKopyala();
        rapor[1] = new PlanDersi("BLM202");
        System.out.println("Çağıranın dizisi: " + giris[0].getKod());
        System.out.println("Rapor kopyası: " + rapor[1].getKod());
        PlanDersi[] saklanan = plan.dersleriKopyala();
        System.out.println("Saklanan plan: " + saklanan[0].getKod() + ", " + saklanan[1].getKod());
    }
}

final class PlanDersi {
    private final String kod;
    PlanDersi(String kod) { this.kod = kod; }
    String getKod() { return kod; }
}

class DersPlani {
    private final PlanDersi[] dersler;
    DersPlani(PlanDersi[] dersler) {
        this.dersler = Arrays.copyOf(dersler, dersler.length);
    }
    PlanDersi[] dersleriKopyala() { return Arrays.copyOf(dersler, dersler.length); }
}
