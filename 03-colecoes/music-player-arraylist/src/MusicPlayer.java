import java.util.ArrayList;
import java.util.List;

public class MusicPlayer {
    private List<Musica> programacao;

    public MusicPlayer() {
        this.programacao = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        programacao.add(musica);
    }

    public void trocarMusica(int posicao1, int posicao2) {
        if (!posicaoValida(posicao1) || !posicaoValida(posicao2)) {
            System.out.println("Posição inválida.");
            return;
        }

        Musica temporaria = programacao.get(posicao1);
        programacao.set(posicao1, programacao.get(posicao2));
        programacao.set(posicao2, temporaria);
    }

    public void removerMusica(int posicao) {
        if (!posicaoValida(posicao)) {
            System.out.println("Posição inválida.");
            return;
        }

        programacao.remove(posicao);
    }

    public void limparLista() {
        programacao.clear();
    }

    public void imprimirRelatorio() {
        if (programacao.isEmpty()) {
            System.out.println("Nenhuma música cadastrada.");
            return;
        }

        for (int i = 0; i < programacao.size(); i++) {
            Musica musica = programacao.get(i);
            System.out.println("Música " + (i + 1) +
                    ": " + musica.getTitulo() +
                    " | " + musica.getGenero() +
                    " | " + musica.getArtista() +
                    " | " + musica.getDuracaoFormatada());
        }
    }

    public void imprimirDuracaoTotal() {
        int totalSegundos = 0;

        for (Musica musica : programacao) {
            totalSegundos += musica.getDuracaoEmSegundos();
        }

        int horas = totalSegundos / 3600;
        int minutos = (totalSegundos % 3600) / 60;
        int segundos = totalSegundos % 60;

        System.out.println("Duração total da programação: " +
                String.format("%02d:%02d:%02d", horas, minutos, segundos));
    }

    private boolean posicaoValida(int posicao) {
        return posicao >= 0 && posicao < programacao.size();
    }
}
