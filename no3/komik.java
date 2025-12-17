package no3;

public class komik extends produk {
    int jumlahHalaman; 

    public komik(int jumlahHalaman, String judul, String penulis) {
        super(judul, penulis);          
        this.jumlahHalaman = jumlahHalaman; 
    }

    @Override
    public void getInfoproduk() {
        System.out.println("--- Info Komik ---");
        super.getInfoproduk();
        System.out.println("Halaman : " + jumlahHalaman + " lembar");
        System.out.println(""); 
    }
}
