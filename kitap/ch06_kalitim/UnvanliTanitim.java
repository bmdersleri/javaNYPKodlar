public class UnvanliTanitim {
    public static void main(String[] args) {
        KisiSatiri temel = new KisiSatiri("Hatice");
        UnvanliSatir uye = new UnvanliSatir("Elif", "Doç. Dr.");
        System.out.println(temel.tanitim());
        System.out.println(uye.tanitim());
    }
}

class KisiSatiri {
    private final String ad;

    KisiSatiri(String ad) {
        this.ad = ad;
    }

    public String tanitim() {
        return "Ad: " + ad;
    }
}

final class UnvanliSatir extends KisiSatiri {
    private final String unvan;

    UnvanliSatir(String ad, String unvan) {
        super(ad);
        this.unvan = unvan;
    }

    @Override
    public String tanitim() {
        return super.tanitim() + " — unvan: " + unvan;
    }
}
