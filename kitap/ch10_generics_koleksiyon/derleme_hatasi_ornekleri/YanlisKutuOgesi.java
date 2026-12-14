public class YanlisKutuOgesi {
    public static void main(String[] args) {
        KayitKutusu<Ders> kutu = new KayitKutusu<>();
        kutu.ekle("NYP101");
    }
}

final class KayitKutusu<T> {
    public void ekle(T oge) {
        java.util.Objects.requireNonNull(oge);
    }
}

final class Ders {
}
