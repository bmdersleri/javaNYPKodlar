// File: Selamlayici.java
// Sadeleştirilmiş dosya: komut satırı argümanlarını selamlar
void main(String[] args) {
    // Hiç argüman yoksa bilgi verilir
    if (args.length == 0) {
        IO.println("Arguman verilmedi");
    }
    // Her argüman için bir selamlama satırı
    for (String ad : args) {
        IO.println("Merhaba, " + ad + "!");
    }
    IO.println("Toplam arguman: " + args.length);
}
