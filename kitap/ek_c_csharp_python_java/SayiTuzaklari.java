public class SayiTuzaklari {
    public static void main(String[] args) {
        // Tamsayı bölmesi sıfıra doğru keser, Python'daki // ise aşağı yuvarlar
        System.out.println("7 / 2 = " + (7 / 2) + ", -7 / 2 = " + (-7 / 2)
                + ", floorDiv = " + Math.floorDiv(-7, 2));
        System.out.println("-7 % 2 = " + (-7 % 2) + ", floorMod = " + Math.floorMod(-7, 2));
        // Taşma sessizce sarar; C#'taki checked bağlamına yakın karşılık addExact'tir
        int enBuyuk = Integer.MAX_VALUE;
        System.out.println("MAX_VALUE + 1 = " + (enBuyuk + 1));
        try {
            Math.addExact(enBuyuk, 1);
        } catch (ArithmeticException hata) {
            System.out.println("addExact: " + hata.getMessage());
        }
        // Java'da byte işaretlidir: -128..127
        System.out.println("(byte) 200 = " + (byte) 200);
        // C#'taki int? yerine Integer; boş kutunun açılması hata verir
        Integer kontenjan = null;
        try {
            int sayi = kontenjan;
            System.out.println(sayi);
        } catch (NullPointerException hata) {
            System.out.println("null kutu açılamadı: NullPointerException");
        }
    }
}
