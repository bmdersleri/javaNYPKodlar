// File: DersKayit.java
// Düzeltilmiş sürüm: ortalama ondalıklı bölmeyle hesaplanır
public class DersKayit {
    public static void main(String[] args) {
        String dersAdi = "Nesneye Yonelik Programlama";
        int kredi = 4;
        int toplamKredi = 15;
        int dersSayisi = 4;
        double ortalamaKredi = (double) toplamKredi / dersSayisi;
        System.out.println("Ders: " + dersAdi);
        System.out.println("Kredi: " + kredi);
        System.out.println("Ortalama kredi: " + ortalamaKredi);
    }
}
