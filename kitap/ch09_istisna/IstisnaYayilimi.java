public class IstisnaYayilimi {
    public static void main(String[] args) {
        try {
            KayitMasasi.basvuruIsle();
            System.out.println("Başvuru sonucu yazıldı.");
        } catch (IllegalStateException hata) {
            System.out.println("Dış işleyici: " + hata.getMessage());
        }
        System.out.println("Sonraki başvuruya hazır.");
    }
}

final class KayitMasasi {
    static void basvuruIsle() {
        System.out.println("Başvuru alındı.");
        new DonemKaydi().dersEkle();
        System.out.println("Başvuru başarıyla tamamlandı.");
    }
}

final class DonemKaydi {
    void dersEkle() {
        System.out.println("Kontenjan denetleniyor.");
        throw new IllegalStateException("Örnek kayıt oturumu dolu");
    }
}
