final class KonsolBildirimi {
    void kabul(String kod) { System.out.println("Kabul: " + kod); }
}
final class KayitMasasi {
    private final KonsolBildirimi bildirim = new KonsolBildirimi();

    void kabulEt(String kod) { bildirim.kabul(kod); }
}

public class SikiBildirim {
    public static void main(String[] args) {
        KayitMasasi masa = new KayitMasasi();
        masa.kabulEt("NYP101");
    }
}
