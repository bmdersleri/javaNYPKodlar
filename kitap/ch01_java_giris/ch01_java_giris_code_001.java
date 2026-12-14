// File: JvmBilgisi.java
// Çalışan JVM'in sistem özelliklerinden kendini tanıtan bilgileri okur
// Çıktı kurulum ve işletim sistemine göre değiştiği için doğrulama atlanır
void main() {
    // Sistem özellikleri JVM tarafından başlangıçta doldurulur
    String javaSurumu = System.getProperty("java.version");
    String sanalMakineAdi = System.getProperty("java.vm.name");
    String isletimSistemi = System.getProperty("os.name");
    String islemciMimarisi = System.getProperty("os.arch");

    // Toplanan bilgiler tek tek ekrana yazılır
    IO.println("Java surumu      : " + javaSurumu);
    IO.println("Sanal makine     : " + sanalMakineAdi);
    IO.println("Isletim sistemi  : " + isletimSistemi);
    IO.println("Islemci mimarisi : " + islemciMimarisi);
}
