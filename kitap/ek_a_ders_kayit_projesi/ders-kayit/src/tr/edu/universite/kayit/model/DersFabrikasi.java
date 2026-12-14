package tr.edu.universite.kayit.model;

public final class DersFabrikasi {
    private DersFabrikasi() { }

    public static Ders olustur(String tur, String kod, String ad, int kredi, OgretimUyesi hoca) {
        return switch (tur) {
            case "Z" -> new ZorunluDers(kod, ad, kredi, hoca);
            case "S" -> new SecmeliDers(kod, ad, kredi, hoca);
            case "L" -> new LaboratuvarliDers(kod, ad, kredi, hoca);
            default -> throw new IllegalArgumentException("Bilinmeyen ders türü: " + tur);
        };
    }

    // İzin listesi kapalı olduğu için default kolu gerekmez
    public static String turEtiketi(Ders ders) {
        return switch (ders) {
            case ZorunluDers z -> "Zorunlu";
            case SecmeliDers s -> "Seçmeli";
            case LaboratuvarliDers l -> "Laboratuvarlı";
        };
    }
}
