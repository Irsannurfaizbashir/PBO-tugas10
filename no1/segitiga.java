package no1;

public class segitiga extends bentuk {
    double alas;
    double tinggi;

    public segitiga(double alas, double tinggi) {
        this.alas = alas;
        this.tinggi = tinggi;
    }

    @Override
    public double luas() {
        double hasil = 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga: " + hasil);
        return hasil;
    }
}
