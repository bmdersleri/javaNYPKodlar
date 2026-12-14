public class DonusDegeriTahmini {
    static int dersEkle(String kod) { return "BLM101".equals(kod) ? -2 : 1; }
    public static void main(String[] args) {
        int sonuc = dersEkle("BLM101");
        System.out.println(sonuc);
        System.out.println(3 + sonuc);
    }
}
