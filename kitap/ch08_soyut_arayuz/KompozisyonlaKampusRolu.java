public class KompozisyonlaKampusRolu {
    public static void main(String[] args) {
        Kisi idil = new Kisi();
        Kisi eskiReferans = idil;
        Rol asistanlik = new AsistanlikRolu();
        idil.rolEkle(asistanlik);
        System.out.println("İdil: " + idil.satir());
        idil.rolCikar(asistanlik);
        System.out.println("İdil: " + eskiReferans.satir());
    }
}
interface Rol { String etiket(); }
final class OgrenciRolu implements Rol {
    public String etiket() { return "öğrenci"; }
}
final class AsistanlikRolu implements Rol {
    public String etiket() { return "asistan"; }
}
final class Kisi {
    private final Rol ogrencilik = new OgrenciRolu();
    private Rol ekRol;
    void rolEkle(Rol rol) { ekRol = rol; }
    boolean rolCikar(Rol rol) {
        if (ekRol != rol) return false;
        ekRol = null;
        return true;
    }
    String satir() {
        return ogrencilik.etiket() + (ekRol == null ? "" : ", " + ekRol.etiket());
    }
}
