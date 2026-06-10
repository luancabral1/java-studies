public class Main {
    public static void main(String[] args) {
        Musica m1 = new Musica("The Scientist", "Rock Alternativo", "Coldplay", 260);
        Musica m2 = new Musica("Bohemian Rhapsody", "Rock", "Queen", 359);
        Musica m3 = new Musica("Mestre da Culinária", "Pimba", "Quim Barreiros", 233);
        Musica m4 = new Musica("Fix You", "Rock Alternativo", "Coldplay", 295);
        Musica m5 = new Musica("Hotel California", "Classic Rock", "Eagles", 390);
        Musica m6 = new Musica("Shape of You", "Pop", "Ed Sheeran", 233);

        MusicPlayer player = new MusicPlayer();

        player.adicionarMusica(m1);
        player.adicionarMusica(m2);
        player.adicionarMusica(m3);
        player.adicionarMusica(m4);
        player.adicionarMusica(m5);
        player.adicionarMusica(m6);

        player.trocarMusica(0, 5);
        player.removerMusica(5);

        player.imprimirRelatorio();
        player.imprimirDuracaoTotal();
    }
}
