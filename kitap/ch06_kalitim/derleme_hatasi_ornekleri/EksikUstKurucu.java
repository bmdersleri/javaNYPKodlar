public class EksikUstKurucu {
    public static void main(String[] args) {
        new OturumOgrencisi();
    }
}

class OturumKisisi {
    OturumKisisi(String ad) {
        System.out.println("Kişi: " + ad);
    }
}

class OturumOgrencisi extends OturumKisisi {
    OturumOgrencisi() {
    }
}
