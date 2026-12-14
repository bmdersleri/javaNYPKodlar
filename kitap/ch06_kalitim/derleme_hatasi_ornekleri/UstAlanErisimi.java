public class UstAlanErisimi {
    public static void main(String[] args) {
        System.out.println(new KayitKisisi().epostaYaz());
    }
}

class OzelKimlik {
    private final String eposta = "hatice@uni.example";
}

class KayitKisisi extends OzelKimlik {
    String epostaYaz() {
        return super.eposta;
    }
}
