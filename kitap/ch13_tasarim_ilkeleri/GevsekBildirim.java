interface KayitBildirimi {
    void kabul(String kod);
}

final class KonsolBildirimi implements KayitBildirimi {
    public void kabul(String kod) { System.out.println("Kabul: " + kod); }
}

final class KayitMasasi {
    private final KayitBildirimi bildirim;

    KayitMasasi(KayitBildirimi bildirim) { this.bildirim = bildirim; }

    void kabulEt(String kod) { bildirim.kabul(kod); }
}

public class GevsekBildirim {
    public static void main(String[] args) {
        KayitMasasi masa = new KayitMasasi(new KonsolBildirimi());
        masa.kabulEt("NYP101");
    }
}
