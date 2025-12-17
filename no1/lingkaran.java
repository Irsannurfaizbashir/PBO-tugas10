package no1;

public class lingkaran extends bentuk{
    double r;

    public lingkaran(double r) {
        this.r = r;
    }

    @Override
    public double luas() {
        double hasil = 3.14 * r * r;
        System.out.println("Luas Lingkaran: " + hasil);
        return hasil;
    }
}
