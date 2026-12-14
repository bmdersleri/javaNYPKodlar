public class DonusumTahmini {
    public static void main(String[] args) {
        // char toplamada int'e yükseltilir
        char harf = 'A';
        int harfKodu = harf + 1;
        char sonrakiHarf = (char) (harf + 1);
        int rakamDegeri = '7' - '0';
        System.out.println(harfKodu + " " + sonrakiHarf + " " + rakamDegeri);

        // Bölmenin tipi işlenenlerin tipine bağlıdır
        System.out.println(5 / 2 * 2.0);
        System.out.println((double) (7 / 2) + " " + (double) 7 / 2);
        int toplamPuan = 235;
        System.out.println(toplamPuan / 3 + " " + toplamPuan % 3 + " " + toplamPuan / 3.0);

        // Çarpım long'a atanmadan önce int olarak hesaplanır
        long otuzGunMilisaniye = 30 * 24 * 60 * 60 * 1000;
        System.out.println(otuzGunMilisaniye);

        // + soldan sağa değerlendirilir: önce sayı toplamı, sonra metin birleştirme
        System.out.println(1 + 2 + "3" + 4 + 5);
    }
}
