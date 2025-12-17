package no6;

public abstract class produk {
    protected String judul;
    protected String penulis;

    public produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getJudul() {
        return judul;
    }

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public void getInfoproduk() {
        System.out.println("Judul   : " + judul);
        System.out.println("Penulis : " + penulis);
    }
}
