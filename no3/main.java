package no3;

public class main {
    public static void main(String[] args) {
         
        komik narutokomik = new komik(500, "Naruto Shipudden", "Masashi Kishimoto");
        games narutogames = new games(80, "Naruto : Ultimate Ninja Storm 4", "BANDAI NAMCO Entertainment");

        narutokomik.getInfoproduk();
        narutogames.getInfoproduk();
    }
}
