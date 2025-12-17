package no7;

public class main {
    public static void main(String[] args) {
        
        Mobil mobil1 = new Mobil();
        mobil1.nama = "Avanza";
        mobil1.jenis = "MPV";
        mobil1.model = "Toyota 2023";
        mobil1.informasi();
        System.out.println(); 

        Pesawat pesawat1 = new Pesawat();
        pesawat1.nama = "Boeing 737";
        pesawat1.jenis = "Komersial";
        pesawat1.model = "Boeing Series";
        pesawat1.informasi();
        System.out.println();

        KapalLaut kapal1 = new KapalLaut();
        kapal1.nama = "Titanic";
        kapal1.jenis = "Pesiar";
        kapal1.model = "White Star Line";
        kapal1.informasi();
    }
}
