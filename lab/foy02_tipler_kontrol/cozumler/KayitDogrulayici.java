public class KayitDogrulayici {
    public static void main(String[] args) {
        String[] dersKodlari = {"BM201", "BM203", "MAT101", "FIZ102"};
        int[] krediler = {6, 5, 4, 4};
        int krediSiniri = 18;
        int toplamKredi = 0;
        StringBuilder eklenenler = new StringBuilder();
        String reddedilen = "yok";

        for (int sira = 0; sira < dersKodlari.length; sira++) {
            // Math.addExact taşmayı sessizce geçirmez
            int yeniToplam = Math.addExact(toplamKredi, krediler[sira]);
            if (yeniToplam > krediSiniri) {
                reddedilen = dersKodlari[sira];
                break;
            }
            toplamKredi = yeniToplam;
            if (eklenenler.length() > 0) {
                eklenenler.append(", ");
            }
            eklenenler.append(dersKodlari[sira]);
        }

        String rapor = """
                Kayıt raporu
                Eklenen: %s
                Reddedilen: %s
                Toplam kredi: %d / %d
                """.formatted(eklenenler, reddedilen, toplamKredi, krediSiniri);
        System.out.print(rapor);
    }
}
