public class VarsayilanCakisma {
    public static void main(String[] args) {
        System.out.println(new BirlesikBelge().satir());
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

final class BirlesikBelge implements KayitGosterimi, TahsilatGosterimi {
}
