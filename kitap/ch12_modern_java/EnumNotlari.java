import java.util.Locale;

enum HarfNotu {
    AA(4.0), BA(3.5), BB(3.0), CB(2.5), FF(0.0);

    private final double katsayi;

    HarfNotu(double katsayi) {
        this.katsayi = katsayi;
    }

    double katsayi() { return katsayi; }
    boolean gectiMi() { return this != FF; }
}

public class EnumNotlari {
    public static void main(String[] args) {
        for (HarfNotu harf : HarfNotu.values()) {
            System.out.println(harf.name() + " " + harf.ordinal() + " "
                    + String.format(Locale.ROOT, "%.2f", harf.katsayi()) + " " + harf.gectiMi());
        }
        System.out.println(HarfNotu.valueOf("AA") == HarfNotu.AA);
        try {
            HarfNotu.valueOf("aa");
        } catch (IllegalArgumentException hata) {
            System.out.println(hata.getClass().getSimpleName());
        }
    }
}
