public class KorumaliEtiket {
    public static void main(String[] args) {
        KartOgrencisi ilk = new KartOgrencisi("K101");
        KartOgrencisi ikinci = new KartOgrencisi("K102");
        System.out.println(ilk.kartSatiri());
        System.out.println(ilk.eslesenKart(ikinci));
        System.out.println(ilk.tanitim());
    }
}

class Kisi {
    private final String kod;
    protected Kisi(String kod) {
        if (kod == null || !kod.matches("K[0-9]{3}")) {
            throw new IllegalArgumentException("Geçersiz kişi kodu");
        }
        this.kod = kod;
    }
    protected final String kimlikEtiketi() { return "Kimlik " + kod; }
    public String tanitim() { return kimlikEtiketi(); }
}

final class KartOgrencisi extends Kisi {
    KartOgrencisi(String kod) { super(kod); }
    public String kartSatiri() { return "Öğrenci kartı — " + kimlikEtiketi(); }
    public String eslesenKart(KartOgrencisi diger) { return "Karşılaştırılan kart — " + diger.kimlikEtiketi(); }
    @Override
    public String tanitim() { return super.tanitim() + " — öğrenci"; }
}
