public class LabSuperHedefi {
    public static void main(String[] args) {
        System.out.println(new KisiSatiri("Hatice").tanitim());
        System.out.println(new OgrenciSatiri("Ahmet").tanitim());
        System.out.println(new BursluSatir("Elif").tanitim());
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

class OgrenciSatiri extends KisiSatiri {
    OgrenciSatiri(String ad) {
        super(ad);
    }
}

final class BursluSatir extends OgrenciSatiri {
    BursluSatir(String ad) {
        super(ad);
    }

    @Override
    public String tanitim() {
        return super.tanitim() + " — burslu";
    }
}
