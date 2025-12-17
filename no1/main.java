package no1;

public class main {

    public static void main(String[] args) {
        bentuk b1 = new bentuk();
        bentuk pp = new persegiPanjang(10, 5);
        bentuk bs = new bujurSangkar(4);
        bentuk sg = new segitiga(6, 8);
        bentuk lk = new lingkaran(7);

        b1.luas();
        pp.luas();
        bs.luas();
        sg.luas();
        lk.luas();
    
    }
    
}
