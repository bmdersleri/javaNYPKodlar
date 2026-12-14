public class KompozisyonlaKampusRolu {
    public static void main(String[] args) {
        Kisi hatice = new Kisi("Hatice");
        Kisi idil = new Kisi("İdil");
        Rol asistanlik = new AsistanlikRolu();

        hatice.rolEkle(new OgrenciRolu());
        idil.rolEkle(new OgrenciRolu());
        idil.rolEkle(asistanlik);
        if (!idil.rolCikar(asistanlik) || idil.satir().contains("asistan")) {
            throw new IllegalStateException("Rol çıkarma başarısız");
        }
        for (Kisi kisi : new Kisi[] {hatice, idil}) {
            System.out.println(kisi.satir());
        }
    }
}

interface Rol {
    String etiket();
}

final class OgrenciRolu implements Rol {
    @Override
    public String etiket() {
        return "öğrenci";
    }
}

final class AsistanlikRolu implements Rol {
    @Override
    public String etiket() {
        return "asistan";
    }
}

final class Kisi {
    private final String ad;
    private final Rol[] roller = new Rol[4];
    private int rolSayisi;

    Kisi(String ad) {
        if (ad == null || ad.isBlank()) {
            throw new IllegalArgumentException("Ad gerekli");
        }
        this.ad = ad;
    }

    void rolEkle(Rol rol) {
        if (rol == null || rolSayisi == roller.length) {
            throw new IllegalArgumentException("Rol eklenemedi");
        }
        for (int i = 0; i < rolSayisi; i++) {
            if (roller[i].etiket().equals(rol.etiket())) {
                throw new IllegalArgumentException("Rol zaten atanmış");
            }
        }
        roller[rolSayisi++] = rol;
    }

    boolean rolCikar(Rol rol) {
        for (int i = 0; i < rolSayisi; i++) {
            if (roller[i] == rol) {
                for (int j = i + 1; j < rolSayisi; j++) {
                    roller[j - 1] = roller[j];
                }
                roller[--rolSayisi] = null;
                return true;
            }
        }
        return false;
    }

    String satir() {
        StringBuilder metin = new StringBuilder(ad).append(": ");
        for (int i = 0; i < rolSayisi; i++) {
            if (i > 0) {
                metin.append(", ");
            }
            metin.append(roller[i].etiket());
        }
        return metin.toString();
    }
}
