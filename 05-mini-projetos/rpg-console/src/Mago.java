public class Mago extends Personagem {
    public Mago(String nome, int vida, int ataque) {
        super(nome, vida, ataque);
    }

    @Override
    public int atacar() {
        return getAtaque() * 2;
    }
}
