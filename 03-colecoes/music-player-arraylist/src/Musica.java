public class Musica {
    private String titulo;
    private String genero;
    private String artista;
    private int duracaoEmSegundos;

    public Musica(String titulo, String genero, String artista, int duracaoEmSegundos) {
        this.titulo = titulo;
        this.genero = genero;
        this.artista = artista;
        this.duracaoEmSegundos = duracaoEmSegundos;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public String getArtista() {
        return artista;
    }

    public int getDuracaoEmSegundos() {
        return duracaoEmSegundos;
    }

    public String getDuracaoFormatada() {
        int minutos = duracaoEmSegundos / 60;
        int segundos = duracaoEmSegundos % 60;
        return String.format("%02d:%02d", minutos, segundos);
    }
}
