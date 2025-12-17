package no7;

public class Mobil extends Kendaraan {
    public String nama;
    public String jenis;

    @Override
    public void informasi() {
        System.out.println("--- Info Mobil ---");
        System.out.println("Nama : " + this.nama);
        System.out.println("Jenis: " + this.jenis);
        super.informasi();
    }
}
