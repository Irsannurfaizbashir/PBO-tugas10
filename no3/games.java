package no3;

public class games extends produk {
     int waktuMain; 

    public games(int waktuMain, String judul, String penulis) {
        super(judul, penulis);   
        this.waktuMain = waktuMain; 
    }

    @Override
    public void getInfoproduk() {
        System.out.println("--- Info Game ---");
        super.getInfoproduk();
        System.out.println("Waktu   : " + waktuMain + " jam Gameplay");
        System.out.println(""); 
    }
}
