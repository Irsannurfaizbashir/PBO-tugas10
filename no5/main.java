
package no5;

public class main {
    public static void main(String[] args) {
        komik manga = new komik(500, "Naruto Shipudden", "Masashi Kishimoto");
        games narutoGames = new games(80, "Naruto : Ultimate Ninja Storm 4", "BANDAI NAMCO Entertainment");

        manga.getInfoproduk();
        narutoGames.getinfoproduk();
        
        manga.setJudul("Boruto: Naruto Next Generations");
        manga.setPenulis("Ukyo Kodachi");
        
        manga.getinfoproduk();
        manga.getinfoproduk();
    }
}
