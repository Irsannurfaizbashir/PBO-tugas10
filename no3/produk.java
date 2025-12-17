package no3;

public class produk {
     String judul;
    String penulis;

    public produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public void getInfoproduk() {
        System.out.println("Judul\t: " + judul);
        System.out.println("Penulis\t: " + penulis);
    }
}
