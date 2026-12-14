public class KrediAsiriYukleme {
    static String krediBicimle(int kredi) {
        return kredi + " kredi";
    }

    static String krediBicimle(int kredi, String dersKodu) {
        return dersKodu + " — " + krediBicimle(kredi);
    }

    static String sinirTuru(long sinir) {
        return "Tam sayı sınırı: " + sinir;
    }

    static String sinirTuru(double sinir) {
        return "Ondalıklı sınır: " + sinir;
    }

    public static void main(String[] args) {
        System.out.println(krediBicimle(4));
        System.out.println(krediBicimle(4, "BLM204"));
        System.out.println(sinirTuru(24));
        System.out.println(sinirTuru(24.0));
    }
}
