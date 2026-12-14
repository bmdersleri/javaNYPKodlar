package tr.edu.universite.kayit.uygulama;

import tr.edu.universite.kayit.model.Ogrenci;

public class KayitEkrani {
    public static void main(String[] args) {
        Ogrenci ogrenci = new Ogrenci("20240001");
        System.out.println(tr.edu.universite.kayit.rapor.Ogrenci.baslik());
        System.out.println("Öğrenci numarası: " + ogrenci.getNumara());
    }
}
