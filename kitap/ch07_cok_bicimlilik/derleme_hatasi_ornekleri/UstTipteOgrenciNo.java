public class UstTipteOgrenciNo {
    public static void main(String[] args) {
        Kisi kisi = new Ogrenci();
        System.out.println(kisi.getOgrenciNo());
    }
}

class Kisi {
}

final class Ogrenci extends Kisi {
    public String getOgrenciNo() {
        return "20240001";
    }
}
