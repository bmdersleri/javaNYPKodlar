public class BosSutunlar {
    public static void main(String[] args) {
        String satir = "NYP101;Yazılım;4;";
        System.out.println(satir.split(";").length);
        String[] alanlar = satir.split(";", -1);
        System.out.println(alanlar.length);
        System.out.println("Son alan boş: " + alanlar[3].isEmpty());
    }
}
