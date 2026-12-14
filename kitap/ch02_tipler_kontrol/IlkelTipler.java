public class IlkelTipler {
    public static void main(String[] args) {
        // Aralıklar sarmalayıcı sınıfların sabitlerinden okunur
        System.out.println("byte : " + Byte.MIN_VALUE + " .. " + Byte.MAX_VALUE);
        System.out.println("int  : " + Integer.MIN_VALUE + " .. " + Integer.MAX_VALUE);

        // Taşma hata vermez, değer başa sarar
        int enBuyukSayi = Integer.MAX_VALUE;
        int tasmisSayi = enBuyukSayi + 1;
        System.out.println("MAX_VALUE + 1 = " + tasmisSayi);
        System.out.println("0.1 + 0.2 = " + (0.1 + 0.2));
        int sayac = 5;
        int onekSonuc = ++sayac;
        int sonekSonuc = sayac++;
        System.out.println("onek=" + onekSonuc + " sonek=" + sonekSonuc + " sayac=" + sayac);

        // Kısa devre: sol işlenen false ise sağ işlenen değerlendirilmez
        int bolen = 0;
        boolean guvenliKosul = bolen != 0 && 10 / bolen > 1;
        System.out.println("Kısa devre sonucu: " + guvenliKosul);

        // Bileşik atama örtük daraltma yapar
        byte kucukDeger = 100;
        kucukDeger += 100;
        System.out.println("byte += 100 : " + kucukDeger);
        System.out.println("7 / 2 = " + (7 / 2) + ", -7 % 2 = " + (-7 % 2)
                + ", floorMod = " + Math.floorMod(-7, 2));
    }
}
