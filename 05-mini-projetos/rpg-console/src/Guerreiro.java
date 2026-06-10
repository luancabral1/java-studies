public class Guerreiro extends Personagem {
    public Guerreiro(String nome, int vida, int ataque) {
        super(nome, vida, ataque);
    }

    @Override
    public int atacar() {
        return getAtaque();
    }
}
