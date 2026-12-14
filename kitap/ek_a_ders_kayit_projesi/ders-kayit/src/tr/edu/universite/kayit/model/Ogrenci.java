package tr.edu.universite.kayit.model;

public final class Ogrenci extends Kisi {
    private final String ogrenciNo;
    private final int sinif;

    public Ogrenci(String ad, String kimlikKodu, String ogrenciNo, int sinif) {
        super(ad, kimlikKodu);
        if (ogrenciNo == null || !ogrenciNo.matches("[0-9]{8}"))
            throw new IllegalArgumentException("Geçersiz öğrenci numarası: " + ogrenciNo);
        if (sinif < 1 || sinif > 4) throw new IllegalArgumentException("Sınıf 1 ile 4 arasında olmalı");
        this.ogrenciNo = ogrenciNo;
        this.sinif = sinif;
    }

    public String getOgrenciNo() { return ogrenciNo; }

    @Override
    public String tanitim() { return kimlikEtiketi() + " | öğrenci no: " + ogrenciNo + ", sınıf: " + sinif; }
}
