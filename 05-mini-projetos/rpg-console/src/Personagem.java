public abstract class Personagem {
    private String nome;
    private int vida;
    private int vidaMaxima;
    private int ataque;

    public Personagem(String nome, int vida, int ataque) {
        setNome(nome);
        setVida(vida);
        this.vidaMaxima = vida;
        setAtaque(ataque);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome inválido.");
        }
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public int getVidaMaxima() {
        return vidaMaxima;
    }

    public void setVida(int vida) {
        if (vida <= 0) {
            throw new IllegalArgumentException("Vida inválida.");
        }
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        if (ataque <= 0) {
            throw new IllegalArgumentException("Ataque inválido.");
        }
        this.ataque = ataque;
    }

    public abstract int atacar();

    public void receberDano(int valor) {
        if (valor < 0) {
            System.out.println("Valor de dano inválido.");
            return;
        }

        vida -= valor;

        if (vida < 0) {
            vida = 0;
        }
    }

    public void curar(int valor) {
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }

        vida = Math.min(vida + valor, vidaMaxima);
    }

    public void mostrar() {
        System.out.println("Nome: " + nome);
        System.out.println("Vida: " + vida + "/" + vidaMaxima);
        System.out.println("Ataque: " + ataque);
    }
}
