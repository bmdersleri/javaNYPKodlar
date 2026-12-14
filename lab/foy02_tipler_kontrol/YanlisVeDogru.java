public class YanlisVeDogru {
    public static void main(String[] args) {
        // Hata 1: içerik karşılaştırmasında == kullanmak
        String girilenKod = new String("BM201");
        String kayitliKod = "BM201";
        System.out.println("YANLIŞ == : " + (girilenKod == kayitliKod));
        System.out.println("DOĞRU equals : " + kayitliKod.equals(girilenKod));

        // Hata 2: String metodunun sonucunu atmak
        String dersKodu = "bm201";
        dersKodu.toUpperCase();
        System.out.println("YANLIŞ: " + dersKodu);
        dersKodu = dersKodu.toUpperCase();
        System.out.println("DOĞRU: " + dersKodu);

        // Hata 3: yüzdeyi tamsayı bölmesiyle hesaplamak
        int gecenOgrenci = 45;
        int toplamOgrenci = 60;
        double yanlisOran = gecenOgrenci / toplamOgrenci * 100;
        double dogruOran = 100.0 * gecenOgrenci / toplamOgrenci;
        System.out.println("YANLIŞ: " + yanlisOran + " DOĞRU: " + dogruOran);

        // Hata 4: Integer değerlerini == ile karşılaştırmak
        Integer ilkNumara = 20250001;
        Integer ikinciNumara = 20250001;
        System.out.println("YANLIŞ == : " + (ilkNumara == ikinciNumara)
                + " DOĞRU equals : " + ilkNumara.equals(ikinciNumara));
    }
}
