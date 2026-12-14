public class EnYuksekKredi {
    static int enYuksekKredi(int[] krediler) {
        int enYuksek = 0;
        for (int kredi : krediler) {
            if (kredi > enYuksek) {
                enYuksek = kredi;
            }
        }
        return enYuksek;
    }

    static int enYuksekKredi(int[][] kayitlar) {
        int enYuksek = 0;
        for (int[] satir : kayitlar) {
            int satirEnYuksek = enYuksekKredi(satir);
            if (satirEnYuksek > enYuksek) {
                enYuksek = satirEnYuksek;
            }
        }
        return enYuksek;
    }

    public static void main(String[] args) {
        System.out.println("Tek satır: " + enYuksekKredi(new int[] {4, 6, 3}));
        System.out.println("Düzensiz dizi: " + enYuksekKredi(new int[][] {{4, 6}, {}, {3}}));
        System.out.println("Uzun satırlı: " + enYuksekKredi(new int[][] {{3}, {5, 3, 4}, {2, 8}}));
        System.out.println("Boş dış dizi: " + enYuksekKredi(new int[0][]));
    }
}
