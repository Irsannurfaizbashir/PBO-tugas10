package no5;

public class games extends produk {
     int waktuMain; 

    public games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);   
        this.waktuMain = waktuMain; 
    }

    @Override
    public void getinfoproduk() {
        System.out.println("--- Info Game ---");
        super.getinfoproduk();
        System.out.println("Waktu   : " + waktuMain + " jam Gameplay");
        System.out.println(""); 
    }
}
