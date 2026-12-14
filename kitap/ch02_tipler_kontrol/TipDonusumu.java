public class TipDonusumu {
    public static void main(String[] args) {
        // Genişletme örtüktür; daraltma açık yazılır ve ondalık kısmı keser
        int tamNot = 85;
        double ondalikNot = tamNot;
        double ortalama = 3.99;
        int kesilmisDeger = (int) ortalama;
        long yuvarlanmisDeger = Math.round(ortalama);
        System.out.println(ondalikNot + " | kesilen: " + kesilmisDeger + ", yuvarlanan: " + yuvarlanmisDeger);
        // Sığmayan değerler sessizce başa sarar
        byte sigmayanByte = (byte) 200;
        int sigmayanInt = (int) 3_000_000_000L;
        System.out.println("byte: " + sigmayanByte + ", int: " + sigmayanInt);
        // İki işlenen de int ise bölme ve çarpma int olarak yapılır
        int toplamPuan = 7;
        int dersSayisi = 2;
        double yanlisOrtalama = toplamPuan / dersSayisi;
        double dogruOrtalama = (double) toplamPuan / dersSayisi;
        long yanlisCarpim = 1_000_000 * 1_000_000;
        long dogruCarpim = 1_000_000L * 1_000_000;
        System.out.println(yanlisOrtalama + " / " + dogruOrtalama + " | " + yanlisCarpim + " / " + dogruCarpim);

        // Math.addExact taşmayı istisnaya çevirir
        try {
            System.out.println(Math.addExact(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException hata) {
            System.out.println("Taşma yakalandı: " + hata.getMessage());
        }
    }
}
