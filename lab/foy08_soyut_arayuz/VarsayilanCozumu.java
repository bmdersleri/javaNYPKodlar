public class VarsayilanCozumu {
    public static void main(String[] args) {
        BirlesikBelge belge = new BirlesikBelge();
        KayitGosterimi kayit = belge;
        TahsilatGosterimi tahsilat = belge;
        System.out.println("Kayıt görünümü: " + kayit.satir());
        System.out.println("Tahsilat görünümü: " + tahsilat.satir());
    }
}

interface KayitGosterimi {
    default String satir() {
        return "Kayıt onaylandı";
    }
}

interface TahsilatGosterimi {
    default String satir() {
        return "Borç işlendi";
    }
}

final class BirlesikBelge implements TahsilatGosterimi, KayitGosterimi {
    @Override
    public String satir() {
        return TahsilatGosterimi.super.satir() + " / " + KayitGosterimi.super.satir();
    }
}
