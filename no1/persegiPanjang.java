package no1;

public class persegiPanjang extends bentuk {
    double panjang;
    double lebar;

    public persegiPanjang(double panjang, double lebar) {
        this.panjang = panjang;
        this.lebar = lebar;
    }

    @Override
    public double luas() {
        double hasil = panjang * lebar;
        System.out.println("Luas Persegi Panjang: " + hasil);
        return hasil;
    }
}
