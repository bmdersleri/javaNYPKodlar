public class AkisTahmini {
    public static void main(String[] args) {
        // Blok gövdeli durumda yield, switch ifadesinin değerini verir
        int notDegeri = 64;
        String yorum = switch (notDegeri / 10) {
            case 10, 9, 8 -> "Başarılı";
            case 7, 6, 5 -> {
                String ek = notDegeri >= 60 ? "orta" : "sınırda";
                yield "Geçer (" + ek + ")";
            }
            default -> "Kaldı";
        };
        System.out.println(yorum);

        // while koşulu önce, do-while koşulu sonra denetler
        int sayac = 0;
        while (sayac > 0) {
            sayac--;
        }
        do {
            sayac++;
        } while (sayac > 5);
        System.out.println("sayac=" + sayac);

        // continue turu atlar, break döngüyü bitirir
        String izlenen = "";
        for (int sira = 0; sira < 5; sira++) {
            if (sira == 1) {
                continue;
            }
            if (sira == 3) {
                break;
            }
            izlenen += sira + ";";
        }
        System.out.println(izlenen);

        // Satır sonundaki ters bölü satır sonunu bastırır
        String tekSatir = """
                Nesneye Yönelik \
                Programlama""";
        System.out.println(tekSatir + " | " + tekSatir.lines().count() + " satır");
    }
}
