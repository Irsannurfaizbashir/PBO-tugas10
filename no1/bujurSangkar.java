package no1;

public class bujurSangkar extends bentuk {
     double sisi;

    public bujurSangkar(double sisi) {
        this.sisi = sisi;
    }

    @Override
    public double luas() {
        double hasil = sisi * sisi;
        System.out.println("Luas Bujur Sangkar: " + hasil);
        return hasil;
    }
}
