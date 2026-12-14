public class NotDokumuBaslangic {
    public static void main(String[] args) {
        String[] satirlar = {"20240001;BLM101;84", "20240002;BLM101", "20240006;BLM204;0"};
        for (String metin : satirlar) {
            String[] alanlar = metin.split(";", -1);
            System.out.println(metin + " | " + alanlar.length + " alan");
        }
    }
}
